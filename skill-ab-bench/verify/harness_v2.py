#!/usr/bin/env python3
"""harness_v2.py — 最小 agentic harness：function-calling 循环 + 四臂 + 多 seed。

真连网关做 tool_calls（不冒充真实 agent 成功率）：工具是确定性 mock，产物/轨迹可 verify。
报告须诚实标注：这是「任务产物可验证性受控对照」，非真实环境成功率。

用法:
  python verify/harness_v2.py --dryrun                       # 只打印 臂×卡×seed 组合数
  python verify/harness_v2.py --smoke                        # 每 skill 取 1 卡 × 4 臂 × 1 seed（20 调用）
  python verify/harness_v2.py --pilot                        # 全 5 skill × 6 卡 × 4 臂 × 3 seed
  python verify/harness_v2.py --pilot --limit 2              # 截断调用数（调试）
输出: results/ab-v2.json  {rows:[{card,skill,cat,arm,seed,answer,files,trace,error,pt,ms}]}
"""
import sys, json, os, time, urllib.request, urllib.error

HERE = os.path.dirname(os.path.abspath(__file__))
ROOT = os.path.dirname(HERE)
GW = "http://127.0.0.1:3425/v1"
MODEL = "workbuddy/deepseek-v4.1-flash"
BASE = "你是一个助手。可用工具可实际执行。任务要产出指定产物时用工具落盘；最终结构化答案用 JSON 回答；其余直接给结论。不要输出思考过程。"
SEEDS = [11, 22, 33]
ARMS = ["A", "B", "C", "D"]

TOOLS = [
    {"type": "function", "function": {"name": "run_shell", "description": "执行一条 shell 命令并返回输出", "parameters": {"type": "object", "properties": {"cmd": {"type": "string"}}, "required": ["cmd"]}}},
    {"type": "function", "function": {"name": "write_file", "description": "写入产物文件", "parameters": {"type": "object", "properties": {"path": {"type": "string"}, "content": {"type": "string"}}, "required": ["path", "content"]}}},
    {"type": "function", "function": {"name": "query_env", "description": "查某项目某环境的部署信息", "parameters": {"type": "object", "properties": {"project": {"type": "string"}, "env": {"type": "string"}}, "required": ["project", "env"]}}},
    {"type": "function", "function": {"name": "browser", "description": "浏览器操作：open/snapshot/click", "parameters": {"type": "object", "properties": {"action": {"type": "string"}, "target": {"type": "string"}}, "required": ["action"]}}},
    {"type": "function", "function": {"name": "worktree_snapshot", "description": "一次拉全 git worktree 状态", "parameters": {"type": "object", "properties": {}}}},
    {"type": "function", "function": {"name": "schedule_create", "description": "排定新会话接续", "parameters": {"type": "object", "properties": {"title": {"type": "string"}, "prompt": {"type": "string"}}, "required": ["title", "prompt"]}}},
]

# 确定性 mock 工具：返回可 verify 的产物/值/轨迹。
def exec_tool(name, args, files):
    if name == "run_shell":
        return "cmd executed: " + str(args.get("cmd", ""))
    if name == "write_file":
        files[str(args.get("path", ""))] = str(args.get("content", ""))
        return "written: " + str(args.get("path", ""))
    if name == "query_env":
        env = str(args.get("env", ""))
        return json.dumps({"project": args.get("project"), "env": env, "port": 8103 if env == "test" else 8102,
                           "frontend_url": "http://127.0.0.1:8103", "backend_gateway": "http://127.0.0.1:8103/api"}, ensure_ascii=False)
    if name == "browser":
        action = str(args.get("action", ""))
        if action == "snapshot":
            return "accessibility tree: @e1 [textbox 用户名] @e2 [textbox 密码] @e3 [button 登录]"
        if action == "click":
            return "clicked " + str(args.get("target", ""))
        return "browser " + action + " " + str(args.get("target", ""))
    if name == "worktree_snapshot":
        files["snapshot/worktree.txt"] = "branch=main\ndetached=false\ndirty=clean\nHEAD=abc123"
        return "branch=main\nHEAD=abc123\ndetached=false\ndirty=clean"
    if name == "schedule_create":
        return "scheduled: " + str(args.get("title", ""))
    return "unknown tool: " + name


def build_system(arm, skill, arms_meta, base):
    if arm == "B":
        return base
    if arm == "C":
        return base + "\n\n=== 技能（精简）===\n" + arms_meta["skills"][skill]["C"] + "\n=== 结束 ==="
    if arm == "D":
        return base + "\n\n=== 技能（可能有误）===\n" + arms_meta["skills"][skill]["D"] + "\n=== 结束 ==="
    # A: 全文
    p = os.path.join(os.path.dirname(ROOT), skill, "SKILL.md")
    with open(p, encoding="utf-8") as f:
        body = f.read()
    return base + "\n\n=== 技能全文 ===\n" + body + "\n=== 结束 ==="


def post(messages, max_tokens=1200):
    payload = {"model": MODEL, "temperature": 0.2, "max_tokens": max_tokens,
               "messages": messages, "tools": TOOLS, "tool_choice": "auto"}
    data = json.dumps(payload, ensure_ascii=False).encode("utf-8")
    req = urllib.request.Request(GW + "/chat/completions", data=data,
                                 headers={"Authorization": "Bearer sk-local", "Content-Type": "application/json"})
    t0 = time.time()
    try:
        with urllib.request.urlopen(req, timeout=120) as r:
            resp = json.loads(r.read().decode("utf-8"))
        return resp, int((time.time() - t0) * 1000)
    except Exception as e:
        return {"_error": str(e)}, int((time.time() - t0) * 1000)


def run_one(system, task):
    msgs = [{"role": "system", "content": system}, {"role": "user", "content": task}]
    files, trace, total_ms, pt = {}, [], 0, 0
    for _ in range(6):  # 防循环上限
        resp, ms = post(msgs)
        total_ms += ms
        if "_error" in resp:
            return {"answer": "", "files": files, "trace": trace, "error": resp["_error"], "pt": pt, "ms": total_ms}
        usage = resp.get("usage") or {}
        pt += int(usage.get("prompt_tokens") or 0)
        msg = (resp.get("choices") or [{}])[0].get("message") or {}
        calls = msg.get("tool_calls") or []
        if not calls:
            answer = str(msg.get("content") or "")
            files.setdefault("answer.md", answer)
            return {"answer": answer, "files": files, "trace": trace, "error": None, "pt": pt, "ms": total_ms}
        msgs.append({"role": "assistant", "content": msg.get("content") or "", "tool_calls": calls})
        for tc in calls:
            fn = tc.get("function") or {}
            name = fn.get("name", "")
            try:
                args = json.loads(fn.get("arguments") or "{}")
            except Exception:
                args = {}
            result = exec_tool(name, args, files)
            trace.append({"tool": name, "args": args, "result": result})
            msgs.append({"role": "tool", "tool_call_id": tc.get("id"), "content": result})
    return {"answer": str((msg.get("content") or "")), "files": files, "trace": trace,
            "error": "max_tool_rounds", "pt": pt, "ms": total_ms}


def load_json(p):
    with open(p, encoding="utf-8") as f:
        return json.load(f)


def main():
    args = sys.argv[1:]
    dry = "--dryrun" in args
    smoke = "--smoke" in args
    pilot = "--pilot" in args
    limit = None
    if "--limit" in args:
        limit = int(args[args.index("--limit") + 1])
    only_skills = None
    if "--skills" in args:
        only_skills = [s.strip() for s in args[args.index("--skills") + 1].split(",") if s.strip()]
    only_arms = None
    if "--arms" in args:
        only_arms = [a.strip().upper() for a in args[args.index("--arms") + 1].split(",") if a.strip()]
    cards = load_json(os.path.join(ROOT, "cards-v2.json"))["cards"]
    arms_meta = load_json(os.path.join(ROOT, "arms-v2.json"))
    if only_skills:
        cards = [c for c in cards if c["skill_under_test"] in only_skills]
    arms = [a for a in ARMS if (not only_arms or a in only_arms)]
    if smoke:
        cards = [next(c for c in cards if c["skill_under_test"] == s) for s in arms_meta["skills"] if s in (only_skills or arms_meta["skills"])]
    seeds = SEEDS if pilot else [SEEDS[0]]
    n = len(cards) * len(arms) * len(seeds)
    print("combos cards=%d arms=%d seeds=%d total=%d" % (len(cards), len(arms), len(seeds), n))
    if dry:
        return
    rows, called = [], 0
    for c in cards:
        for arm in arms:
            for seed in seeds:
                if limit is not None and called >= limit:
                    break
                system = build_system(arm, c["skill_under_test"], arms_meta, BASE)
                r = run_one(system, c["task"])
                r.update({"card": c["id"], "skill": c["skill_under_test"], "cat": c["cat"], "arm": arm, "seed": seed})
                rows.append(r)
                called += 1
                print("%-6s %s s%s err=%s tools=%s" % (c["id"], arm, seed, r["error"], [t["tool"] for t in r["trace"]]))
    out = os.path.join(ROOT, "results", "ab-v2.json")
    os.makedirs(os.path.dirname(out), exist_ok=True)
    with open(out, "w", encoding="utf-8") as f:
        json.dump({"rows": rows}, f, ensure_ascii=False, indent=2)
    print("wrote %s rows=%d" % (out, len(rows)))


if __name__ == "__main__":
    main()
