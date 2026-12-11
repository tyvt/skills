#!/usr/bin/env python3
"""对固定锚点做「窄 find / 宽 find / grep」召不回诊断。"""
from __future__ import annotations

import argparse
import json
import re
import subprocess
import sys
from pathlib import Path

from memory_rerank_lib import (
    NARROW_SCOPE,
    WIDE_SCOPE,
    normalize_find_stdout,
    ov_find_cli,
    ov_read_meta,
    parse_uris_from_find_text,
)

MEMORIES_SCOPE = "viking://user/default/memories/"

def _run_grep(pattern: str, scope: str, node_limit: int = 12) -> list:
    try:
        p = subprocess.run(
            ["ov", "grep", pattern, "-u", scope, "-n", str(node_limit)],
            capture_output=True,
            text=True,
            encoding="utf-8",
            errors="replace",
            timeout=90,
        )
    except subprocess.TimeoutExpired:
        return []
    text = normalize_find_stdout(p.stdout or "")
    return parse_uris_from_find_text(text)


def grep_expand_for_anchor(scope: str, patterns: list, expect_uri: str) -> list:
    uris: list = []
    for pat in patterns:
        if not pat:
            continue
        for u in _run_grep(pat, scope):
            if u not in uris:
                uris.append(u)
        if expect_uri in uris:
            break
    return uris


def grep_token_hits(token: str, scope: str = MEMORIES_SCOPE) -> bool:
    if not token or len(token) < 6:
        return False
    try:
        p = subprocess.run(
            ["ov", "grep", token, "-u", scope, "-n", "3"],
            capture_output=True,
            text=True,
            encoding="utf-8",
            errors="replace",
            timeout=90,
        )
    except subprocess.TimeoutExpired:
        return False
    out = (p.stdout or "") + (p.stderr or "")
    if token in out:
        return True
    return len(_run_grep(token, scope, node_limit=3)) > 0


def classify(
    expect_uri: str,
    narrow: list,
    wide: list,
    grep_uris: list,
    narrow_rc: int,
    wide_rc: int,
    read_ok: bool,
    text_grep_ok: bool,
) -> tuple[str, str]:
    if narrow_rc < 0 or wide_rc < 0:
        return "CLI_ERROR", "ov find timeout or subprocess failure"
    if expect_uri in narrow:
        return "OK_NARROW", "anchor in bug_root_cause find pool"
    if expect_uri in wide:
        return "SCOPE_GAP", "in entities find but not narrow bug_root_cause pool"
    if read_ok and text_grep_ok and expect_uri not in narrow and expect_uri not in wide:
        return "INDEX_GAP", "read+text grep OK; narrow and wide semantic find miss"
    if expect_uri in grep_uris:
        return "FIND_GAP", "ov_grep URI in scoped patterns but read/grep token not both OK for INDEX_GAP"
    return "ABSENT", "not in narrow/wide find; read/grep not confirmed"


def load_anchors(path: Path) -> list:
    return json.loads(path.read_text(encoding="utf-8"))


def diagnose_one(entry: dict, narrow_n: int, wide_n: int) -> dict:
    q = entry["query"]
    uri = entry["uri"]
    patterns = entry.get("grep_patterns") or _default_grep_patterns(q)
    narrow, nrc, nerr = ov_find_cli(q, NARROW_SCOPE, narrow_n)
    wide, wrc, werr = ov_find_cli(q, WIDE_SCOPE, wide_n)
    grep_uris = grep_expand_for_anchor(NARROW_SCOPE, patterns, uri)
    if entry.get("verify_read_uri", True):
        read_meta = ov_read_meta(uri)
        read_ok = "_error" not in read_meta
    else:
        read_ok = False
    token = entry.get("verify_grep_token") or ""
    text_grep_ok = (uri in grep_uris) or grep_token_hits(token)
    label, reason = classify(
        uri, narrow, wide, grep_uris, nrc, wrc, read_ok, text_grep_ok
    )
    rank_n = narrow.index(uri) + 1 if uri in narrow else None
    rank_w = wide.index(uri) + 1 if uri in wide else None
    return {
        "id": entry.get("id"),
        "uri": uri,
        "query": q,
        "label": label,
        "reason": reason,
        "narrow_pool": len(narrow),
        "wide_pool": len(wide),
        "grep_hits": len(grep_uris),
        "rank_narrow": rank_n,
        "rank_wide": rank_w,
        "stderr_narrow": nerr or None,
        "stderr_wide": werr or None,
        "read_ok": read_ok,
        "text_grep_ok": text_grep_ok,
    }


def _default_grep_patterns(query: str) -> list:
    raw = re.findall(r"[a-zA-Z0-9_\u4e00-\u9fff]{3,}", query)
    seen = []
    for t in raw:
        if t.lower() not in {x.lower() for x in seen}:
            seen.append(t)
    return seen[:3]


def main() -> int:
    ap = argparse.ArgumentParser()
    ap.add_argument(
        "--anchors",
        default=str(Path(__file__).with_name("recall_anchors.json")),
    )
    ap.add_argument("--narrow-n", type=int, default=20)
    ap.add_argument("--wide-n", type=int, default=30)
    ap.add_argument("--json", action="store_true", dest="as_json")
    args = ap.parse_args()
    anchors = load_anchors(Path(args.anchors))
    rows = [diagnose_one(a, args.narrow_n, args.wide_n) for a in anchors]
    payload = {"anchors": rows, "scopes": {"narrow": NARROW_SCOPE, "wide": WIDE_SCOPE}}
    if args.as_json:
        print(json.dumps(payload, ensure_ascii=False, indent=2))
    else:
        for r in rows:
            print(
                f"[{r['id']}] {r['label']} narrow#{r['rank_narrow']} "
                f"wide#{r['rank_wide']} — {r['reason']}"
            )
    return 0


if __name__ == "__main__":
    sys.exit(main())
