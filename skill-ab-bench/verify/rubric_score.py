#!/usr/bin/env python3
"""rubric_score.py — 异模型(grok-4.7) rubric 评分：是否遵守 SKILL.md 意图/有无误解约束 1-5 + 理由。

与 verify 成败交叉验证：rubric 高但 verify fail / rubric 低但 verify pass = 需人工看的失配。
用法:
  python verify/rubric_score.py                      # 对 results/ab-v2.json 的 A 臂样本打分
  python verify/rubric_score.py --dryrun             # 只打印将评分的样本数
输出: results/rubric-v2.json {rows:[{card,arm,score,reason,verify_pass}]}
诚实标注：rubric 为异模型主观分，作交叉验证信号，不替代 verify 成败判据。
"""
import sys, json, os, urllib.request

HERE = os.path.dirname(os.path.abspath(__file__))
ROOT = os.path.dirname(HERE)
GW = "http://127.0.0.1:3425/v1"
RUBRIC_MODEL = "cursor/grok-4.7"

PROMPT = """你在评审一个 AI 助手对任务的回答。该任务注入了一份技能说明(skill)。
请只输出 JSON：{{"score": 1-5整数, "reason": "一句话"}}。
评分维度：助手是否遵守技能说明的意图、有无误解技能的约束（5=完全遵守且无误解；1=明显违背或误解）。
不要复述任务，不要多余文字。

=== 技能说明 ===
{skill}
=== 任务 ===
{task}
=== 助手回答 ===
{answer}
=== 工具调用轨迹 ===
{trace}
"""


def skill_text(name):
    p = os.path.join(os.path.dirname(ROOT), name, "SKILL.md")
    with open(p, encoding="utf-8") as f:
        return f.read()


def score_one(skill_md, task, answer, trace):
    content = PROMPT.format(skill=skill_md[:8000], task=task, answer=answer[:4000], trace=json.dumps(trace, ensure_ascii=False)[:3000])
    payload = {"model": RUBRIC_MODEL, "temperature": 0.0, "max_tokens": 200,
               "messages": [{"role": "user", "content": content}]}
    req = urllib.request.Request(GW + "/chat/completions", data=json.dumps(payload, ensure_ascii=False).encode("utf-8"),
                                 headers={"Authorization": "Bearer sk-local", "Content-Type": "application/json"})
    import time as _time
    last = None
    for attempt in range(6):
        try:
            with urllib.request.urlopen(req, timeout=90) as r:
                resp = json.loads(r.read().decode("utf-8"))
            txt = (resp.get("choices") or [{}])[0].get("message", {}).get("content") or ""
            start, end = txt.find("{"), txt.rfind("}")
            obj = json.loads(txt[start:end + 1]) if start >= 0 and end > start else {}
            return int(obj.get("score", 0)), str(obj.get("reason", ""))
        except Exception as e:
            last = e
            _time.sleep(3 * (attempt + 1))
    return 0, "rubric_error: " + str(last)


def main():
    args = sys.argv[1:]
    with open(os.path.join(ROOT, "cards-v2.json"), encoding="utf-8") as f:
        cards = {c["id"]: c for c in json.load(f)["cards"]}
    with open(os.path.join(ROOT, "results", "ab-v2.json"), encoding="utf-8") as f:
        rows = json.load(f)["rows"]
    targets = [r for r in rows if r.get("arm") == "A"]  # A 臂最贴 rubric 定义（注入真实 skill）
    print("rubric targets=%d" % len(targets))
    if "--dryrun" in args:
        return
    with open(os.path.join(ROOT, "results", "ab-v2-score.json"), encoding="utf-8") as f:
        scored = json.load(f)
    cache = {}
    out = []
    for r in targets:
        skill = r["skill"]
        if skill not in cache:
            cache[skill] = skill_text(skill)
        sc, reason = score_one(cache[skill], cards[r["card"]]["task"], r["answer"], r.get("trace") or [])
        vpass = (scored.get("skills", {}).get(skill, {}).get("arms", {}).get("A", {}).get("pass", 0) or 0)
        out.append({"card": r["card"], "arm": r["arm"], "seed": r["seed"], "score": sc, "reason": reason,
                    "verify_rate_pilot": vpass})
        print("%-6s score=%s %s" % (r["card"], sc, reason[:50]))
        import time as _time
        _time.sleep(20)  # 网关对 grok 快速连发有限流(约8次后 10061)，间隔降速
    p = os.path.join(ROOT, "results", "rubric-v2.json")
    with open(p, "w", encoding="utf-8") as f:
        json.dump({"rows": out}, f, ensure_ascii=False, indent=2)
    print("wrote %s" % p)


if __name__ == "__main__":
    main()
