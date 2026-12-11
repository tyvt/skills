#!/usr/bin/env python3
"""离线 A/B：ov find 基线 vs changed_files 路径词加权重排（模拟 frontmatter 过滤不可用时的消费）。"""
import json
import re
import subprocess
import sys
from pathlib import Path

ANCHORS = [
    {
        "id": "data-property",
        "uri": "viking://user/default/memories/entities/bug_root_cause/estate-manage/data-property-2aea534b-bug_root_cause.md",
        "query": "RLockUtil 分布式锁 死锁 redisson",
    },
    {
        "id": "delete-id",
        "uri": "viking://user/default/memories/entities/bug_root_cause/删除_ID_不匹配.md",
        "query": "AppropriateTable planDetailId fundPlanDetailId 删除 null",
    },
    {
        "id": "zs-table",
        "uri": "viking://user/default/memories/entities/bug_root_cause/-2-0/zhi2-web-admin-666278cd-bug_root_cause.md",
        "query": "zs-table fill-height 表格底部空白",
        "find_scope": "viking://user/default/memories/entities/",
        "find_limit": 30,
    },
    {
        "id": "decision-range",
        "uri": "viking://user/default/memories/entities/bug_root_cause/-G/zhi1-web-admin-0ae4ef90-bug_root_cause.md",
        "query": "DecisionRangeTable rowSelectable 表决范围",
    },
]


def ov_find(query: str, limit: int = 20, scope_uri: str | None = None):
    scope = scope_uri or "viking://user/default/memories/entities/bug_root_cause/"
    cmd = ["ov", "find", query, "-u", scope, "-n", str(limit)]
    p = subprocess.run(
        cmd, capture_output=True, text=True,
        encoding="utf-8", errors="replace", timeout=120,
    )
    text = p.stdout or ""
    marks = ["Ranked by relevance", "results"]
    cut = len(text)
    for mk in marks:
        pos = text.find(mk)
        if pos != -1:
            cut = min(cut, pos)
    if cut < len(text):
        text = text[cut:]
    # ov table output wraps long URIs across lines (e.g. ...bug_\n   root_cause.md).
    text = re.sub(
        r"(viking://user/default/memories/entities/[^\n]*?)\n\s+([^\n\s]+\.md)\b",
        r"\1\2",
        text,
    )
    uris = []
    for m in re.finditer(
        r"(viking://user/default/memories/entities/[^\s]+\.md)",
        text,
    ):
        u = m.group(1).strip()
        if ".overview.md" in u or u in uris:
            continue
        uris.append(u)
    return uris, p.returncode


def ov_read_meta(uri: str) -> dict:
    p = subprocess.run(
        ["ov", "read", uri],
        capture_output=True, text=True,
        encoding="utf-8", errors="replace", timeout=60,
    )
    if p.returncode != 0:
        return {}
    txt = p.stdout or ""
    m = re.match(r"---\n(.*?)\n---", txt, re.S)
    meta = {}
    body = txt
    if m:
        body = txt[m.end():]
        for line in m.group(1).splitlines():
            if ":" in line:
                k, v = line.split(":", 1)
                meta[k.strip()] = v.strip()
    title_m = re.search(r"^#\s+(.+)", body.lstrip(), re.M)
    if title_m:
        meta["_title"] = title_m.group(1).strip()
    return meta


def token_overlap_bonus(query: str, text: str) -> float:
    if not text:
        return 0.0
    ql = set(re.findall(r"[a-zA-Z0-9_]{3,}", query.lower()))
    if not ql:
        return 0.0
    tl = set(re.findall(r"[a-zA-Z0-9_]{3,}", text.lower()))
    return len(ql & tl) / len(ql)


def path_bonus(query: str, changed_files: str) -> float:
    if not changed_files:
        return 0.0
    ql = set(re.findall(r"[a-zA-Z0-9_]{3,}", query.lower()))
    if not ql:
        return 0.0
    best = 0.0
    for pth in changed_files.split(","):
        pth = pth.strip()
        pl = set(re.findall(r"[a-zA-Z0-9_]{3,}", pth.lower()))
        best = max(best, len(ql & pl) / len(ql))
    return best


def rerank(query: str, uris: list) -> list:
    rows = []
    for i, u in enumerate(uris):
        meta = ov_read_meta(u)
        cf = meta.get("changed_files", "")
        pb = path_bonus(query, cf)
        tb = token_overlap_bonus(
            query, (meta.get("_title") or "") + " " + cf,
        )
        rows.append({
            "uri": u,
            "rank_baseline": i + 1,
            "path_bonus": round(pb, 3),
            "title_bonus": round(tb, 3),
            "changed_files": cf[:80] + ("…" if len(cf) > 80 else ""),
            "sort_key": (i + 1) - pb * 10 - tb * 5,
        })
    rows.sort(key=lambda r: (r["sort_key"], r["rank_baseline"]))
    for j, r in enumerate(rows, 1):
        r["rank_rerank"] = j
    return rows


def main():
    report = {"anchors": [], "summary": {}}
    improved = worse = same = missing = 0
    for a in ANCHORS:
        uris, rc = ov_find(
            a["query"],
            limit=a.get("find_limit", 20),
            scope_uri=a.get(
                "find_scope",
                "viking://user/default/memories/entities/bug_root_cause/",
            ),
        )
        anchor = a["uri"]
        rb = None
        for i, u in enumerate(uris, 1):
            if u == anchor:
                rb = i
                break
        pool = list(uris)
        if rb is None:
            rb = len(pool) + 1
            if anchor not in pool:
                pool.append(anchor)
        rows = rerank(a["query"], pool)
        rr = None
        for r in rows:
            if r["uri"] == anchor:
                rr = r["rank_rerank"]
                break
        if rr is None:
            missing += 1
        elif rr < rb:
            improved += 1
        elif rr > rb:
            worse += 1
        else:
            same += 1
        top_b = uris[:5]
        top_r = [r["uri"] for r in sorted(rows, key=lambda x: x["rank_rerank"])[:5]]
        report["anchors"].append({
            "id": a["id"],
            "query": a["query"],
            "anchor_uri": anchor,
            "find_rc": rc,
            "hit_pool_size": len(uris),
            "anchor_rank_baseline": rb,
            "anchor_rank_rerank": rr,
            "baseline_top5": top_b,
            "rerank_top5": top_r,
            "detail": rows[:8],
        })
    report["summary"] = {
        "improved": improved,
        "worse": worse,
        "same": same,
        "anchor_not_in_pool": missing,
        "note": "rerank sort_key = baseline_rank - 10*path_bonus; ov find 不支持 frontmatter 过滤",
    }
    out = Path(__file__).with_name("changed_files_ab_report.json")
    out.write_text(json.dumps(report, ensure_ascii=False, indent=2), encoding="utf-8")
    print(json.dumps(report["summary"], ensure_ascii=False))
    for x in report["anchors"]:
        print(
            f"[{x['id']}] pool={x['hit_pool_size']} "
            f"anchor base#{x['anchor_rank_baseline']} rerank#{x['anchor_rank_rerank']}"
        )
    return 0


if __name__ == "__main__":
    sys.exit(main())
