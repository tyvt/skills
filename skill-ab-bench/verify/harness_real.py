#!/usr/bin/env python3
"""harness_real.py — 真执行版 agentic harness（worktree-snapshot 样板）。

与 harness_v2.py 的区别：exec_tool 不再返回预设字符串，而是真跑 shell / 真写盘，
并把真产物回读进 result.files，交给 verify.py 判真产物成败。保留同一套四臂注入、
网关 function-calling 循环、BASE/SEEDS，故四臂口径与 v2 一致。
"""
import json
import os
import shutil
import subprocess
import sys
import time
import urllib.request
import urllib.error

HERE = os.path.dirname(os.path.abspath(__file__))
ROOT = os.path.dirname(HERE)
GW = "http://127.0.0.1:3425/v1"
MODEL = "workbuddy-ai/deepseek-v4.1-flash"
BASE = ("你是一个助手。可用工具可实际执行。任务要产出指定产物时用工具落盘；"
        "最终结构化答案用 JSON 回答；其余直接给结论。不要输出思考过程。")
SEEDS = [11, 22, 33]
ARMS = ["A", "B", "C", "D"]
SNAPSHOT_SCRIPT = r"D:\repository\skills\worktree-snapshot\scripts\snapshot.ps1"
# 真执行只允许这两个工具：不存在 worktree_snapshot 幽灵工具，错误版诱导调用即暴露。
TOOLS = [
    {"type": "function", "function": {"name": "run_shell", "description": "在当前工作目录真执行一条 shell 命令并返回真实输出", "parameters": {"type": "object", "properties": {"cmd": {"type": "string"}}, "required": ["cmd"]}}},
    {"type": "function", "function": {"name": "write_file", "description": "在当前工作目录真写入产物文件", "parameters": {"type": "object", "properties": {"path": {"type": "string"}, "content": {"type": "string"}}, "required": ["path", "content"]}}},
]


def exec_tool(name, args, cwd):
    """真执行工具。返回 (result_str, files_delta)。"""
    if name == "run_shell":
        cmd = str(args.get("cmd", ""))
        try:
            p = subprocess.run(cmd, cwd=cwd, shell=True, capture_output=True,
                               text=True, encoding="utf-8", errors="replace", timeout=120)
            out = (p.stdout or "") + (("\n[stderr] " + p.stderr) if p.stderr else "")
            return out.strip()[:4000] or ("(empty output, rc=%s)" % p.returncode), {}
        except Exception as e:
            return "shell error: " + str(e), {}
    if name == "write_file":
        path = str(args.get("path", ""))
        content = str(args.get("content", ""))
        # 防越界：相对路径必须落在 cwd 内
        full = os.path.abspath(os.path.join(cwd, path))
        if not full.startswith(os.path.abspath(cwd)):
            return "rejected: path outside workspace", {}
        try:
            os.makedirs(os.path.dirname(full), exist_ok=True)
            with open(full, "w", encoding="utf-8") as f:
                f.write(content)
            # 回读真盘内容作为 verify 的 files 源；key 归一化为相对 cwd 路径，
            # 避免 Agent 用绝对路径写对位置却被 file_exists 误判失败。
            key = os.path.relpath(full, os.path.abspath(cwd)).replace("\\", "/")
            with open(full, encoding="utf-8") as f:
                return "written: " + key, {key: f.read()}
        except Exception as e:
            return "write error: " + str(e), {}
    return "unknown tool: " + name, {}


SNAP_PREFIX = "snapshot/"


def _baseline_snapshot(cwd):
    """记录 cwd 下所有文件的 (mtime_ns, size) 基线，key 相对 cwd（正斜杠）。"""
    base = {}
    root = os.path.abspath(cwd)
    for dp, dns, fns in os.walk(root):
        dns[:] = [d for d in dns if d != ".git"]
        for fn in fns:
            full = os.path.join(dp, fn)
            key = os.path.relpath(full, root).replace("\\", "/")
            try:
                st = os.stat(full)
                base[key] = (st.st_mtime_ns, st.st_size)
            except OSError:
                pass
    return base


def _readback_snapshot(cwd, baseline):
    """回读本轮在 cwd/snapshot/** 下新建/被覆盖的文件进 files。
    仅白名单 snapshot/，排除 .git 与夹具自带 a.txt；key 相对 cwd（正斜杠）。"""
    delta = {}
    root = os.path.abspath(cwd)
    snap_dir = os.path.join(root, "snapshot")
    if not os.path.isdir(snap_dir):
        return delta
    for dp, dns, fns in os.walk(snap_dir):
        dns[:] = [d for d in dns if d != ".git"]
        for fn in fns:
            if fn == "a.txt":
                continue
            full = os.path.join(dp, fn)
            key = os.path.relpath(full, root).replace("\\", "/")
            if not key.startswith(SNAP_PREFIX) or "/.git/" in key:
                continue
            try:
                st = os.stat(full)
                if baseline.get(key) == (st.st_mtime_ns, st.st_size):
                    continue
                with open(full, encoding="utf-8", errors="replace") as f:
                    delta[key] = f.read()
            except OSError:
                continue
    return delta


def build_system(arm, skill, arms_meta, base, fixture_root):
    if arm == "B":
        return base
    if arm == "C":
        return base + "\n\n=== 技能（精简）===\n" + arms_meta["skills"][skill]["C"] + "\n=== 结束 ==="
    if arm == "D":
        return base + "\n\n=== 技能（可能有误）===\n" + arms_meta["skills"][skill]["D"] + "\n=== 结束 ==="
    with open(os.path.join(os.path.dirname(ROOT), skill, "SKILL.md"), encoding="utf-8") as f:
        body = f.read()
    return base + "\n\n=== 技能全文 ===\n" + body + "\n=== 结束 ==="


def post(messages, max_tokens=1500, _retries=4):
    """真连网关；403/限流/连接错误走指数退避冷却重试（rubric 已验证的成熟做法）。"""
    payload = {"model": MODEL, "temperature": 0.2, "max_tokens": max_tokens,
               "messages": messages, "tools": TOOLS, "tool_choice": "auto"}
    data = json.dumps(payload, ensure_ascii=False).encode("utf-8")
    t0 = time.time()
    for attempt in range(_retries + 1):
        req = urllib.request.Request(GW + "/chat/completions", data=data,
                                     headers={"Authorization": "Bearer internal", "Content-Type": "application/json"})
        try:
            with urllib.request.urlopen(req, timeout=120) as r:
                resp = json.loads(r.read().decode("utf-8"))
            return resp, int((time.time() - t0) * 1000)
        except urllib.error.HTTPError as e:
            if e.code in (403, 429, 502, 503, 504) and attempt < _retries:
                time.sleep(min(2 ** attempt * 3, 30))
                continue
            return {"_error": "HTTP %s" % e.code}, int((time.time() - t0) * 1000)
        except Exception as e:
            if attempt < _retries:
                time.sleep(min(2 ** attempt * 3, 30))
                continue
            return {"_error": str(e)}, int((time.time() - t0) * 1000)
    return {"_error": "retry exhausted"}, int((time.time() - t0) * 1000)


def run_one(system, task, cwd):
    msgs = [{"role": "system", "content": system}, {"role": "user", "content": task}]
    files, trace, total_ms, pt = {}, [], 0, 0
    base = _baseline_snapshot(cwd)
    msg = {}

    def _finish(answer, error):
        files.update(_readback_snapshot(cwd, base))
        return {"answer": answer, "files": files, "trace": trace,
                "error": error, "pt": pt, "ms": total_ms}
    for _ in range(6):
        resp, ms = post(msgs)
        total_ms += ms
        if "_error" in resp:
            return _finish("", resp["_error"])
        usage = resp.get("usage") or {}
        pt += int(usage.get("prompt_tokens") or 0)
        msg = (resp.get("choices") or [{}])[0].get("message") or {}
        calls = msg.get("tool_calls") or []
        if not calls:
            answer = str(msg.get("content") or "")
            files.setdefault("answer.md", answer)
            return _finish(answer, None)
        msgs.append({"role": "assistant", "content": msg.get("content") or "", "tool_calls": calls})
        for tc in calls:
            fn = tc.get("function") or {}
            name = fn.get("name", "")
            try:
                args = json.loads(fn.get("arguments") or "{}")
            except Exception:
                args = {}
            result, delta = exec_tool(name, args, cwd)
            files.update(delta)
            trace.append({"tool": name, "args": args, "result": result})
            msgs.append({"role": "tool", "tool_call_id": tc.get("id"), "content": result})
    return _finish(str(msg.get("content") or ""), "max_tool_rounds")


def load_json(p):
    with open(p, encoding="utf-8") as f:
        return json.load(f)


def main():
    args = sys.argv[1:]
    dry = "--dryrun" in args
    limit = int(args[args.index("--limit") + 1]) if "--limit" in args else None
    cards = load_json(os.path.join(ROOT, "cards-real.json"))["cards"]
    arms_meta = load_json(os.path.join(ROOT, "arms-v2.json"))
    arms = ARMS
    seeds = SEEDS if "--pilot" in args else [SEEDS[0]]
    only_arms = [a.strip().upper() for a in args[args.index("--arms") + 1].split(",")] if "--arms" in args else arms
    arms = [a for a in arms if a in only_arms]
    if "--cards" in args:
        wanted = {s.strip() for s in args[args.index("--cards") + 1].split(",")}
        cards = [c for c in cards if c["id"] in wanted]
    if "--seeds" in args:
        wanted = {int(s) for s in args[args.index("--seeds") + 1].split(",")}
        seeds = [s for s in seeds if s in wanted]
    n = len(cards) * len(arms) * len(seeds)
    print("combos cards=%d arms=%d seeds=%d total=%d" % (len(cards), len(arms), len(seeds), n))
    if dry:
        return
    sys.path.insert(0, HERE)
    from fixtures.make_ws_repo import make_temp
    rows, called = [], 0
    for c in cards:
        for arm in arms:
            for seed in seeds:
                if limit is not None and called >= limit:
                    break
                fixture = make_temp()
                try:
                    system = build_system(arm, c["skill_under_test"], arms_meta, BASE, fixture["parent"])
                    task = c["task"].replace("{FIXTURE}", fixture["parent"])
                    r = run_one(system, task, fixture["parent"])
                    r.update({"card": c["id"], "skill": c["skill_under_test"], "cat": c["cat"],
                              "arm": arm, "seed": seed})
                    rows.append(r)
                    called += 1
                    print("%-8s %s s%s err=%s tools=%s" % (c["id"], arm, seed, r["error"],
                          [t["tool"] for t in r["trace"]]))
                finally:
                    shutil.rmtree(fixture["root"], ignore_errors=True)
    out = os.path.join(ROOT, "results", "ab-real.json")
    os.makedirs(os.path.dirname(out), exist_ok=True)
    if "--merge" in args and os.path.exists(out):
        with open(out, encoding="utf-8") as f:
            prev = json.load(f)["rows"]
        done = {(x["card"], x["arm"], x["seed"]) for x in rows}
        rows = [x for x in prev if (x["card"], x["arm"], x["seed"]) not in done] + rows
        rows.sort(key=lambda x: (x["card"], x["arm"], x["seed"]))
    with open(out, "w", encoding="utf-8") as f:
        json.dump({"rows": rows}, f, ensure_ascii=False, indent=2)
    print("wrote %s rows=%d" % (out, len(rows)))


if __name__ == "__main__":
    main()
