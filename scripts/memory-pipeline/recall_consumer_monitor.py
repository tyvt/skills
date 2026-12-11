#!/usr/bin/env python3
"""日检 agent_recall_rerank 代理指标，滚动 3 日判定 recall-core.mjs 二期门控。

真人「接受率」暂无埋点时的代理（严格 pass）：
  - uris_top 非空
  - 锚点 URI 在 rerank top3
  - grep_expand_count == 0（未走消费层 grep 扩池兜底）

数据目录：~/.dsh/cache/recall-consumer-monitor/
"""
from __future__ import annotations

import argparse
import json
import sys
from datetime import datetime, timedelta, timezone
from pathlib import Path
from zoneinfo import ZoneInfo

from agent_recall_rerank import build_pool
from memory_rerank_lib import NARROW_SCOPE
from rerank_memories import merge_baseline_order, rerank_pool

HERE = Path(__file__).resolve().parent
ANCHORS_PATH = HERE / "recall_anchors.json"
CACHE_ROOT = Path.home() / ".dsh" / "cache" / "recall-consumer-monitor"
TOP_K = 3
ROLLING_DAYS = 3


def load_anchors() -> list:
    return json.loads(ANCHORS_PATH.read_text(encoding="utf-8"))


def evaluate_anchor(
    anchor: dict,
    limit: int = 12,
    grep_expand: bool = False,
    fallback_grep: bool = True,
) -> dict:
    q = anchor["query"]
    expect = anchor["uri"]
    find_uris, grep_uris = build_pool(
        q, NARROW_SCOPE, limit, grep_expand, fallback_grep
    )
    pool = merge_baseline_order(find_uris, grep_uris)
    ranked = rerank_pool(q, pool)
    top = ranked[:limit]
    uris_top = [r.uri for r in top]
    top3 = uris_top[:TOP_K]
    rank = uris_top.index(expect) + 1 if expect in uris_top else None
    in_top3 = expect in top3
    empty = len(uris_top) == 0
    grep_n = len(grep_uris)
    strict_pass = (not empty) and in_top3 and grep_n == 0
    return {
        "id": anchor.get("id"),
        "expect_uri": expect,
        "uris_top_len": len(uris_top),
        "uris_top_empty": empty,
        "anchor_rank": rank,
        "anchor_in_top3": in_top3,
        "find_count": len(find_uris),
        "grep_expand_count": grep_n,
        "strict_pass": strict_pass,
    }


def run_snapshot() -> dict:
    anchors = load_anchors()
    rows = [evaluate_anchor(a) for a in anchors]
    regression = [a for a in anchors if a.get("regression")]
    reg_ids = {a["id"] for a in regression}
    reg_rows = [r for r in rows if r["id"] in reg_ids] or rows
    all_strict = all(r["strict_pass"] for r in rows)
    reg_strict = all(r["strict_pass"] for r in reg_rows)
    any_empty = any(r["uris_top_empty"] for r in rows)
    tz = ZoneInfo("Asia/Shanghai")
    now = datetime.now(tz)
    day_key = now.strftime("%Y-%m-%d")
    return {
        "ts": now.isoformat(),
        "day": day_key,
        "anchors": rows,
        "summary": {
            "count": len(rows),
            "strict_pass_all": all_strict,
            "strict_pass_regression": reg_strict,
            "any_uris_top_empty": any_empty,
            "strict_pass_rate": sum(1 for r in rows if r["strict_pass"]) / len(rows)
            if rows
            else 0.0,
        },
        "day_pass_strict": all_strict,
    }


def persist(snapshot: dict) -> Path:
    CACHE_ROOT.mkdir(parents=True, exist_ok=True)
    day = snapshot["day"]
    day_path = CACHE_ROOT / f"daily-{day}.json"
    history_path = CACHE_ROOT / "daily-history.jsonl"
    line = json.dumps(snapshot, ensure_ascii=False)
    day_path.write_text(json.dumps(snapshot, ensure_ascii=False, indent=2), encoding="utf-8")
    with history_path.open("a", encoding="utf-8") as f:
        f.write(line + "\n")
    return day_path


def rolling_gate(tz: ZoneInfo | None = None) -> dict:
    tz = tz or ZoneInfo("Asia/Shanghai")
    today = datetime.now(tz).date()
    days_status = []
    for i in range(ROLLING_DAYS):
        d = today - timedelta(days=i)
        key = d.strftime("%Y-%m-%d")
        p = CACHE_ROOT / f"daily-{key}.json"
        if not p.exists():
            days_status.append({"day": key, "present": False, "day_pass_strict": False})
            continue
        data = json.loads(p.read_text(encoding="utf-8"))
        days_status.append(
            {
                "day": key,
                "present": True,
                "day_pass_strict": bool(data.get("day_pass_strict")),
            }
        )
    ready = all(
        x["present"] and x["day_pass_strict"] for x in days_status[:ROLLING_DAYS]
    )
    return {
        "rolling_days": ROLLING_DAYS,
        "days": days_status,
        "plugin_gate_ready": ready,
        "hint": (
            "可评估 recall-core.mjs 二期下沉"
            if ready
            else "继续观察消费层；不稳定勿固化到插件"
        ),
    }


def main() -> int:
    ap = argparse.ArgumentParser()
    ap.add_argument("--json", action="store_true", dest="as_json")
    ap.add_argument("--no-write", action="store_true", help="只打印不写 cache")
    args = ap.parse_args()
    snap = run_snapshot()
    if not args.no_write:
        persist(snap)
    gate = rolling_gate()
    out = {"snapshot": snap, "plugin_gate": gate}
    if args.as_json:
        print(json.dumps(out, ensure_ascii=False, indent=2))
    else:
        s = snap["summary"]
        print(
            f"day={snap['day']} strict_all={s['strict_pass_all']} "
            f"empty_any={s['any_uris_top_empty']} rate={s['strict_pass_rate']:.2f}"
        )
        print(f"plugin_gate_ready={gate['plugin_gate_ready']} — {gate['hint']}")
        for r in snap["anchors"]:
            print(
                f"  [{r['id']}] top3={r['anchor_in_top3']} grep+={r['grep_expand_count']} "
                f"strict={r['strict_pass']}"
            )
    return 0 if snap["day_pass_strict"] else 1


if __name__ == "__main__":
    sys.exit(main())
