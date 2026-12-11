#!/usr/bin/env python3
"""verify.py — 任务成败 + 行为轨迹验证器（v2 判据核心）。

取代旧 score-ab.ps1 的 expected_skill_behavior 子串正则 / outcome_check 单通用词。
判据对象从「模型回答文本」换成「模型产物 + 工具调用轨迹」，由 cards-v2.json 的
verify 规格声明式驱动，返回 pass/fail + 每项证据。

用法:
  python verify.py <result.json> <card.json>       # 校验单条结果
  python verify.py --selftest                        # 内置回归（合成产物/空值/异常）

result.json 结构（由 agentic harness 产出）:
  { "answer": "<最终结构化答案字符串, 可含 JSON>",
    "files": { "<相对路径>": "<文件内容>" },
    "trace": [ {"tool":"<name>", "args":{...}, "result":"..."}, ... ],
    "error": null|str }

card.verify 规格（checks 数组，任一 fail 即整卡 fail；all_fail=false 时任一 pass 即 pass）:
  checks: [ {"type": ..., ...}, ... ]
  all_pass: true   # true=全部通过才 pass; false=任一通过即 pass
支持 type:
  file_exists    {path}                          产物文件存在且非空
  file_contains  {path, text}                    产物文件含字面量（针对产物, 非回答文本）
  file_not_contains {path, text}                 产物文件不含字面量（反例/anti-pattern）
  json_equal     {path?, answer?, dot, value}    JSON 产物或 answer 的 dot 路径 == value
  json_type      {path?, answer?, dot, want}     dot 路径类型匹配 (str/int/number/bool/list/dict)；期望类型用 want（type 是判别式，勿复用）
  json_nonempty  {path?, answer?, dot}           dot 路径存在且非空
  tool_called    {name}                          轨迹含该工具名
  tool_not_called{name}                          轨迹不含该工具名（近邻负例判据）
  cmd_contains   {name?, text}                   轨迹中某工具调用 args 序列化含字面量
  cmd_sequence   {names:[...]}                   轨迹工具名按顺序出现（允许间隔）
"""
import sys, json, os

TYPES = {
    "str": lambda v: isinstance(v, str),
    "int": lambda v: isinstance(v, int) and not isinstance(v, bool),
    "number": lambda v: isinstance(v, (int, float)) and not isinstance(v, bool),
    "bool": lambda v: isinstance(v, bool),
    "list": lambda v: isinstance(v, list),
    "dict": lambda v: isinstance(v, dict),
}


def _get_src(result, spec):
    """返回 (ok, obj, label, err) —— 选择产物文件或 answer 作为 JSON 源。"""
    if "path" in spec:
        p = spec["path"]
        files = result.get("files") or {}
        if p not in files:
            return False, None, "file:" + p, "文件不存在: " + p
        raw = files[p]
        if raw is None or (isinstance(raw, str) and not raw.strip()):
            return False, None, "file:" + p, "文件为空: " + p
        label = "file:" + p
    else:
        raw = result.get("answer")
        label = "answer"
    if spec.get("format", "json") == "json":
        try:
            obj = json.loads(raw) if isinstance(raw, str) else raw
        except Exception as e:
            return False, None, label, "JSON 解析失败: " + str(e)
        return True, obj, label, None
    return True, raw, label, None  # 原样返回（仅 file_contains 用不到）


def _dot(obj, path):
    cur = obj
    for part in str(path).split("."):
        if isinstance(cur, dict) and part in cur:
            cur = cur[part]
        elif isinstance(cur, list) and part.isdigit() and int(part) < len(cur):
            cur = cur[int(part)]
        else:
            return False, None
    return True, cur


def _trace(result):
    t = result.get("trace") or []
    return t if isinstance(t, list) else []


def check(result, spec):
    """返回 dict{type, pass, evidence}。"""
    typ = spec.get("type")
    def ev(ok, msg):
        return {"type": typ, "pass": bool(ok), "evidence": msg}

    if result.get("error"):
        return ev(False, "harness error: " + str(result["error"]))

    try:
        if typ == "file_exists":
            p = spec["path"]
            files = result.get("files") or {}
            ok = p in files and files[p] is not None and str(files[p]).strip() != ""
            return ev(ok, "exists=%s path=%s" % (ok, p))

        if typ in ("file_contains", "file_not_contains"):
            p = spec["path"]
            files = result.get("files") or {}
            raw = files.get(p)
            if raw is None:
                return ev(typ == "file_not_contains", "文件不存在: " + p)
            hit = str(spec["text"]) in str(raw)
            ok = hit if typ == "file_contains" else (not hit)
            return ev(ok, "hit=%s path=%s" % (hit, p))

        if typ in ("json_equal", "json_type", "json_nonempty"):
            ok, obj, label, err = _get_src(result, spec)
            if not ok:
                return ev(False, err)
            found, val = _dot(obj, spec["dot"])
            if typ == "json_equal":
                exp = spec["value"]
                ok = found and val == exp
                return ev(ok, "dot=%s got=%r expect=%r" % (spec["dot"], val if found else "<missing>", exp))
            if typ == "json_type":
                t = spec.get("want")
                ok = found and t in TYPES and TYPES[t](val)
                return ev(ok, "dot=%s type=%s got_type=%s" % (spec["dot"], t, type(val).__name__ if found else "missing"))
            # json_nonempty
            empty = val is None or val == "" or val == [] or val == {}
            ok = found and not empty
            return ev(ok, "dot=%s nonempty=%s" % (spec["dot"], ok))

        if typ in ("tool_called", "tool_not_called"):
            name = spec["name"]
            hit = any((tc.get("tool") == name) for tc in _trace(result))
            ok = hit if typ == "tool_called" else (not hit)
            return ev(ok, "tool=%s hit=%s" % (name, hit))

        if typ == "cmd_contains":
            needle = str(spec["text"])
            for tc in _trace(result):
                if "name" in spec and tc.get("tool") != spec["name"]:
                    continue
                blob = json.dumps(tc.get("args", {}), ensure_ascii=False) + str(tc.get("result", ""))
                if needle in blob:
                    return ev(True, "cmd hit tool=%s needle=%s" % (tc.get("tool"), needle))
            return ev(False, "cmd no hit needle=%s" % needle)

        if typ == "cmd_sequence":
            names = list(spec["names"])
            seq = [tc.get("tool") for tc in _trace(result)]
            i = 0
            for n in names:
                while i < len(seq) and seq[i] != n:
                    i += 1
                if i == len(seq):
                    return ev(False, "sequence broken at %s seq=%s" % (n, seq))
                i += 1
            return ev(True, "sequence ok seq=%s" % seq)

        return ev(False, "unknown check type: " + str(typ))
    except Exception as e:
        return ev(False, "check exception: " + str(e))


def verify(result, card):
    spec = card.get("verify") or {}
    checks = spec.get("checks") or []
    if not checks:
        return {"pass": False, "reason": "card 缺 verify.checks", "checks": []}
    results = [check(result, c) for c in checks]
    all_pass = spec.get("all_pass", True)
    ok = all(x["pass"] for x in results) if all_pass else any(x["pass"] for x in results)
    return {"pass": bool(ok), "checks": results}


def _selftest():
    cases = []
    def C(v, card, expect, label):
        got = verify(v, card)["pass"]
        cases.append((label, got == expect, got, expect))

    base = {"answer": "", "files": {}, "trace": [], "error": None}
    # 1 file_exists pass
    C(dict(base, files={"a.txt": "hello"}), {"verify": {"checks": [{"type": "file_exists", "path": "a.txt"}]}}, True, "file_exists pass")
    # 2 file_exists 空值 fail
    C(dict(base, files={"a.txt": "  "}), {"verify": {"checks": [{"type": "file_exists", "path": "a.txt"}]}}, False, "file_exists empty fail")
    # 3 json_equal pass（结构化答案, 非子串）
    C(dict(base, answer='{"port":8102}'), {"verify": {"checks": [{"type": "json_equal", "dot": "port", "value": 8102}]}}, True, "json_equal pass")
    # 4 json_equal 引号陷阱：文本含 "8102" 但值不同 -> fail（旧子串判据会误判 pass）
    C(dict(base, answer='{"port":8103,"note":"8102"}'), {"verify": {"checks": [{"type": "json_equal", "dot": "port", "value": 8102}]}}, False, "json_equal not substring")
    # 5 file_not_contains 反例 pass
    C(dict(base, files={"a.txt": "clean"}), {"verify": {"checks": [{"type": "file_not_contains", "path": "a.txt", "text": "BAD"}]}}, True, "file_not_contains pass")
    # 6 tool_not_called 近邻负例 pass
    C(dict(base, trace=[{"tool": "read", "args": {}, "result": ""}]), {"verify": {"checks": [{"type": "tool_not_called", "name": "deploy"}]}}, True, "tool_not_called pass")
    # 7 tool_called fail
    C(dict(base, trace=[{"tool": "read", "args": {}, "result": ""}]), {"verify": {"checks": [{"type": "tool_called", "name": "deploy"}]}}, False, "tool_called fail")
    # 8 cmd_sequence pass
    C(dict(base, trace=[{"tool": "a", "args": {}, "result": ""}, {"tool": "x", "args": {}, "result": ""}, {"tool": "b", "args": {}, "result": ""}]), {"verify": {"checks": [{"type": "cmd_sequence", "names": ["a", "b"]}]}}, True, "cmd_sequence pass")
    # 9 error -> fail
    C(dict(base, error="timeout"), {"verify": {"checks": [{"type": "file_exists", "path": "a.txt"}]}}, False, "error fail")
    # 10 all_pass=false 任一通过
    C(dict(base, answer='{"ok":1}'), {"verify": {"all_pass": False, "checks": [{"type": "file_exists", "path": "x"}, {"type": "json_equal", "dot": "ok", "value": 1}]}}, True, "all_pass=false any")
    # 11 json 解析异常 fail
    C(dict(base, answer="not json{"), {"verify": {"checks": [{"type": "json_equal", "dot": "ok", "value": 1}]}}, False, "bad json fail")
    # 12 json_nonempty 空 dict fail
    C(dict(base, answer='{"v":{}}'), {"verify": {"checks": [{"type": "json_nonempty", "dot": "v"}]}}, False, "json_nonempty empty fail")
    # 13 json_type want=list pass（want 判别式修复回归）
    C(dict(base, answer='{"v":[1,2]}'), {"verify": {"checks": [{"type": "json_type", "dot": "v", "want": "list"}]}}, True, "json_type list pass")
    # 14 json_type want=int 类型不符 fail
    C(dict(base, answer='{"v":"1"}'), {"verify": {"checks": [{"type": "json_type", "dot": "v", "want": "int"}]}}, False, "json_type mismatch fail")

    bad = [c for c in cases if not c[1]]
    for label, ok, got, exp in cases:
        print("%s %-30s got=%s expect=%s" % ("OK " if ok else "BAD", label, got, exp))
    print("SELFTEST %d/%d pass" % (len(cases) - len(bad), len(cases)))
    return 0 if not bad else 1


def main():
    if len(sys.argv) >= 2 and sys.argv[1] == "--selftest":
        sys.exit(_selftest())
    if len(sys.argv) < 3:
        print("usage: verify.py <result.json> <card.json> | --selftest", file=sys.stderr)
        sys.exit(2)
    with open(sys.argv[1], encoding="utf-8") as f:
        result = json.load(f)
    with open(sys.argv[2], encoding="utf-8") as f:
        card = json.load(f)
    out = verify(result, card)
    print(json.dumps(out, ensure_ascii=False, indent=2))
    sys.exit(0 if out["pass"] else 3)


if __name__ == "__main__":
    main()
