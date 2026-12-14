#!/usr/bin/env python3
"""score_real.py — 真执行样板四臂评分：复用 verify.py 判据 + score_v2 Wilson CI 口径。

用法: python verify/score_real.py [--golden]
  --golden  跑 verify.py selftest，确认判据回归仍全绿
输出: results/ab-real-score.json + 控制台四臂表
"""
import json
import os
import sys

HERE = os.path.dirname(os.path.abspath(__file__))
ROOT = os.path.dirname(HERE)
sys.path.insert(0, HERE)
import verify as V

ARMS = ["A", "B", "C", "D"]


def wilson(k, n, z=1.96):
    if n == 0:
        return (0.0, 0.0)
    p = k / n
    den = 1 + z * z / n
    cen = p + z * z / (2 * n)
    adj = z * ((p * (1 - p) / n + z * z / (4 * n * n)) ** 0.5)
    return ((cen - adj) / den, (cen + adj) / den)


def load(p):
    with open(p, encoding="utf-8") as f:
        return json.load(f)


def main():
    if "--golden" in sys.argv:
        sys.exit(V._selftest())
    rows = load(os.path.join(ROOT, "results", "ab-real.json"))["rows"]
    cards = {c["id"]: c for c in load(os.path.join(ROOT, "cards-real.json"))["cards"]}
    stat = {a: {"pass": 0, "n": 0, "pt": 0, "ms": 0, "fail": []} for a in ARMS}
    infra = {a: 0 for a in ARMS}
    mt = {a: 0 for a in ARMS}
    for r in rows:
        arm = r.get("arm")
        if arm not in stat:
            continue
        err = str(r.get("error") or "")
        if err == "format_error":
            continue  # 仅协议级格式错误归零；max_tool_rounds 是行为失败，必须留在分母里
        if err.startswith("HTTP ") or "timed out" in err.lower() or "urlopen" in err.lower() or "connection" in err.lower():
            infra[arm] += 1
            continue  # 网关/网络故障＝基础设施噪声，剔除并单独报告
        if err == "max_tool_rounds":
            mt[arm] += 1
        card = cards.get(r.get("card"))
        if not card:
            continue
        ok = V.verify(r, card)
        s = stat[arm]
        s["n"] += 1
        s["pt"] += int(r.get("pt") or 0)
        s["ms"] += int(r.get("ms") or 0)
        if ok["pass"]:
            s["pass"] += 1
        else:
            s["fail"].append({"card": r["card"], "seed": r.get("seed"),
                              "checks": [c for c in ok.get("checks", []) if not c["pass"]]})
    out = {"arms": {}, "infra_skipped": infra, "max_tool_rounds": mt}
    print("%-4s %8s %8s %14s %10s %10s %6s %6s" % ("arm", "pass/n", "rate", "Wilson95CI", "avg_pt", "avg_ms", "mt", "infra"))
    for a in ARMS:
        s = stat[a]
        rate = s["pass"] / s["n"] if s["n"] else 0.0
        lo, hi = wilson(s["pass"], s["n"])
        avg_pt = int(s["pt"] / s["n"]) if s["n"] else 0
        avg_ms = int(s["ms"] / s["n"]) if s["n"] else 0
        out["arms"][a] = {"pass": s["pass"], "n": s["n"], "rate": round(rate, 4),
                          "ci": [round(lo, 4), round(hi, 4)], "avg_pt": avg_pt, "avg_ms": avg_ms,
                          "fail": s["fail"]}
        print("%-4s %8s %8.3f [%0.3f,%0.3f] %10d %10d %6d %6d" %
              (a, "%d/%d" % (s["pass"], s["n"]), rate, lo, hi, avg_pt, avg_ms, mt[a], infra[a]))
    if stat["A"]["n"] and stat["C"]["n"]:
        ac = (stat["A"]["pt"] / stat["A"]["n"]) - (stat["C"]["pt"] / stat["C"]["n"])
        out["A_minus_C_pt"] = round(ac, 1)
        print("A-C avg_pt = %+.1f" % ac)
    dst = os.path.join(ROOT, "results", "ab-real-score.json")
    with open(dst, "w", encoding="utf-8") as f:
        json.dump(out, f, ensure_ascii=False, indent=2)
    print("wrote %s" % dst)


if __name__ == "__main__":
    main()
