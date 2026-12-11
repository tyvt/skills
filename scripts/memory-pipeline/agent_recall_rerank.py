#!/usr/bin/env python3
"""Agent 消费层入口：find(+可选 grep 扩池) + changed_files 重排，输出待 read 的 URI 列表。"""
from __future__ import annotations

import argparse
import json
import sys

# 复用既有 grep-expand 实现
from rerank_memories import merge_baseline_order, pick_grep_patterns, rerank_pool
from memory_rerank_lib import NARROW_SCOPE, WIDE_SCOPE, ov_find_cli


def build_pool(
    query: str,
    scope: str,
    limit: int,
    grep_expand: bool,
    fallback_grep: bool,
) -> tuple[list, list]:
    find_uris, rc, err = ov_find_cli(query, scope, limit)
    if rc < 0:
        return [], []
    grep_uris: list = []
    need = grep_expand or len(find_uris) < 4
    if not need and fallback_grep and find_uris:
        probe = rerank_pool(query, find_uris)
        top = probe[: min(5, len(probe))]
        if top and all(r.path_score == 0.0 for r in top):
            need = True
    if need:
        from rerank_memories import ov_grep_expand

        grep_uris = ov_grep_expand(scope, pick_grep_patterns(query))
    return find_uris, grep_uris


def main() -> int:
    ap = argparse.ArgumentParser()
    ap.add_argument("query")
    ap.add_argument("-u", "--scope", default=NARROW_SCOPE)
    ap.add_argument("-n", "--limit", type=int, default=12)
    ap.add_argument("--wide", action="store_true", help="use entities scope")
    ap.add_argument("--grep-expand", action="store_true")
    ap.add_argument("--no-fallback-grep", action="store_true")
    ap.add_argument("--json", action="store_true", dest="as_json")
    args = ap.parse_args()
    scope = WIDE_SCOPE if args.wide else args.scope
    find_uris, grep_uris = build_pool(
        args.query,
        scope,
        max(args.limit, 20) if args.wide else args.limit,
        args.grep_expand,
        not args.no_fallback_grep,
    )
    pool = merge_baseline_order(find_uris, grep_uris)
    ranked = rerank_pool(args.query, pool)
    top = ranked[: args.limit]
    payload = {
        "query": args.query,
        "scope_uri": scope,
        "find_count": len(find_uris),
        "grep_expand_count": len(grep_uris),
        "uris_top": [r.uri for r in top],
        "reranked": [
            {
                "uri": r.uri,
                "rank_baseline": r.rank_baseline,
                "rank_rerank": r.rank_rerank,
                "path_score": r.path_score,
                "title_score": r.title_score,
            }
            for r in top
        ],
        "agent_hint": "Call mcp__openviking__read on uris_top before relying on semantic search alone.",
    }
    if args.as_json:
        print(json.dumps(payload, ensure_ascii=False, indent=2))
    else:
        print(f"scope={scope} find={len(find_uris)} grep+={len(grep_uris)}")
        for r in top:
            print(f"#{r.rank_rerank} path={r.path_score} {r.uri}")
    return 0


if __name__ == "__main__":
    sys.exit(main())
