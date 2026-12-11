#!/usr/bin/env python3
"""score_v2.py — 四臂成功率聚合 + golden 回归（判据全部委托 verify.py）。

用法:
  python verify/score_v2.py --golden                       # 跑 golden.json 回归，全过 exit 0
  python verify/score_v2.py <results> <cards> <out.json>   # 聚合四臂 -> out.json

results 结构: { "rows": [ {card,skill,cat,arm,seed,answer,files,trace,error,pt,ms}, ... ] }
判据红线: 不读 expected_skill_behavior / outcome_check 子串；只调 verify.verify()。
format_error: error 非空 / trace 非 list / files 非 dict / answer 非 str -> 计入 format_error，排除出分母。
"""
import sys, json, os, statistics
from verify import verify

HERE = os.path.dirname(os.path.abspath(__file__))


def _valid_shape(r):
    return (not r.get("error")) and isinstance(r.get("trace"), list) and isinstance(r.get("files"), dict) and isinstance(r.get("answer"), str)


def run_golden():
    with open(os.path.join(HERE, "golden.json"), encoding="utf-8") as f:
        cases = json.load(f)["cases"]
    bad = []
    for c in cases:
        got = verify(c["result"], c["card"])["pass"]
        ok = got == c["expect_pass"]
        print("%s %-28s got=%s expect=%s" % ("OK " if ok else "BAD", c["id"], got, c["expect_pass"]))
        if not ok:
            bad.append(c["id"])
    print("GOLDEN %d/%d pass" % (len(cases) - len(bad), len(cases)))
    return 0 if not bad else 1


def _wilson(k, n, z=1.96):
    """Wilson 95% CI —— 小样本成功率区间，非退化判据。"""
    if n == 0:
        return [0.0, 0.0]
    p = k / n
    d = 1 + z * z / n
    c = (p + z * z / (2 * n)) / d
    h = z * ((p * (1 - p) / n + z * z / (4 * n * n)) ** 0.5) / d
    return [round(max(0.0, c - h), 4), round(min(1.0, c + h), 4)]


def aggregate(rows, cards):
    card_map = {c["id"]: c for c in cards}
    by_skill_arm = {}
    format_errors = 0
    for r in rows:
        if not _valid_shape(r):
            format_errors += 1
            continue
        card = card_map.get(r.get("card"))
        if not card:
            format_errors += 1
            continue
        passed = verify(r, card)["pass"]
        key = (r.get("skill"), r.get("arm"))
        by_skill_arm.setdefault(key, []).append((passed, r.get("pt") or 0, r.get("ms") or 0))

    skills = {}
    for (skill, arm), vals in by_skill_arm.items():
        n = len(vals)
        k = sum(1 for v in vals if v[0])
        skills.setdefault(skill, {})[arm] = {
            "n": n, "pass": k, "rate": round(k / n, 4) if n else 0.0,
            "ci95": _wilson(k, n),
            "avg_pt": round(statistics.mean(v[1] for v in vals), 1),
            "avg_ms": round(statistics.mean(v[2] for v in vals), 1),
        }

    out = {"format_error": format_errors, "skills": {}}
    for skill, arms in skills.items():
        out["skills"][skill] = {
            "arms": arms,
            "a_minus_c_pt": (round(arms.get("A", {}).get("avg_pt", 0) - arms.get("C", {}).get("avg_pt", 0), 1)
                             if "A" in arms and "C" in arms else None),
        }
    return out


def main():
    if len(sys.argv) >= 2 and sys.argv[1] == "--golden":
        sys.exit(run_golden())
    if len(sys.argv) < 4:
        print("usage: score_v2.py --golden | <results> <cards> <out.json>", file=sys.stderr)
        sys.exit(2)
    with open(sys.argv[1], encoding="utf-8") as f:
        rows = json.load(f).get("rows", [])
    with open(sys.argv[2], encoding="utf-8") as f:
        cards = json.load(f).get("cards", [])
    out = aggregate(rows, cards)
    with open(sys.argv[3], "w", encoding="utf-8") as f:
        json.dump(out, f, ensure_ascii=False, indent=2)
    print("scored rows=%d format_error=%d skills=%d" % (len(rows), out["format_error"], len(out["skills"])))
    sys.exit(0)


if __name__ == "__main__":
    main()
