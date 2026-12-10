#!/usr/bin/env python3
"""消费层：ov find 召回 + changed_files 路径词重排（可选 grep 扩召回）。

OpenViking 分层 find 可能只返回目录 overview；子树内用 --grep-expand 把 grep 命中的 .md 并入候选池再重排。
"""
from __future__ import annotations

import argparse
import json
import re
import subprocess
import sys
from dataclasses import dataclass, asdict
from typing import List, Optional, Sequence, Tuple

URI_RE = re.compile(r"(viking://user/default/memories/[^\s]+\.md)")
TOKEN_RE = re.compile(r"[a-zA-Z0-9_\u4e00-\u9fff]{2,}")


def extract_viking_uris(stdout: str) -> List[str]:
    """ov grep / find 常把 URI 折行（含 `bug_` + 换行 + `root_cause.md`）。"""
    text = stdout.replace("\r", "")
    prefix = "viking://user/default/memories/"
    uris: List[str] = []
    i = 0
    while True:
        j = text.find(prefix, i)
        if j < 0:
            break
        k = j + len(prefix)
        parts = [prefix]
        while k < len(text):
            if text[k] in " \t\n\r":
                k += 1
                continue
            if text[k : k + 3].lower() == ".md":
                parts.append(".md")
                k += 3
                break
            ch = text[k]
            if re.match(r"[\w\-/.%\u4e00-\u9fff]", ch):
                parts.append(ch)
                k += 1
                continue
            break
        uri = "".join(parts)
        if uri.endswith(".md") and ".overview.md" not in uri and uri not in uris:
            uris.append(uri)
        i = max(k, j + 1)
    return uris


@dataclass
class RankedMemory:
    uri: str
    rank_baseline: int
    rank_rerank: int
    path_score: float
    title_score: float
    combined_score: float
    changed_files: str
    memory_type: str
    title: str


def _run(cmd: Sequence[str], timeout: int = 120) -> Tuple[int, str, str]:
    p = subprocess.run(
        list(cmd),
        capture_output=True,
        text=True,
        encoding="utf-8",
        errors="replace",
        timeout=timeout,
    )
    return p.returncode, p.stdout or "", p.stderr or ""


def _normalize_ov_text_blob(stdout: str) -> str:
    """ov grep 会把长 URI 折行；合并为单行便于正则抽取。"""
    return re.sub(r"\s+", " ", stdout)


def extract_uris_from_find_output(stdout: str) -> List[str]:
    return extract_viking_uris(stdout)


def ov_find(query: str, scope_uri: str, limit: int) -> List[str]:
    rc, out, err = _run(
        ["ov", "find", query, "-u", scope_uri, "-n", str(limit)]
    )
    if rc != 0:
        print(f"[warn] ov find rc={rc}: {err[-300:]}", file=sys.stderr)
    return extract_uris_from_find_output(out)


def ov_grep_expand(scope_uri: str, patterns: List[str], node_limit: int = 20) -> List[str]:
    uris: List[str] = []
    for pat in patterns:
        if not pat or len(pat) < 2:
            continue
        rc, out, err = _run(
            ["ov", "grep", pat, "-u", scope_uri, "-n", str(node_limit)]
        )
        if rc != 0:
            continue
        for u in extract_viking_uris(out):
            if u not in uris:
                uris.append(u)
    return uris


def parse_memory_body(text: str) -> Tuple[dict, str]:
    meta: dict = {}
    m = re.match(r"---\n(.*?)\n---", text, re.S)
    body = text
    if m:
        for line in m.group(1).splitlines():
            if ":" in line:
                k, v = line.split(":", 1)
                meta[k.strip()] = v.strip()
        body = text[m.end() :]
    title_m = re.search(r"^#\s+(.+)", body.strip(), re.M)
    title = title_m.group(1).strip() if title_m else ""
    return meta, title


def ov_read(uri: str) -> Tuple[dict, str]:
    rc, out, _ = _run(["ov", "read", uri], timeout=60)
    if rc != 0:
        return {}, ""
    return parse_memory_body(out)


def query_tokens(query: str) -> List[str]:
    raw = TOKEN_RE.findall(query.lower())
    seen = set()
    out = []
    for t in raw:
        if t in seen:
            continue
        seen.add(t)
        out.append(t)
    return out


def token_overlap_score(query: str, corpus: str) -> float:
    ql = query_tokens(query)
    if not ql:
        return 0.0
    cl = set(TOKEN_RE.findall(corpus.lower()))
    if not cl:
        return 0.0
    hit = sum(1 for t in ql if t in cl or any(t in c or c in t for c in cl))
    return hit / len(ql)


def path_score_from_changed_files(query: str, changed_files: str) -> float:
    if not changed_files:
        return 0.0
    ql = [t for t in query_tokens(query) if re.search(r"[a-zA-Z0-9_]", t)]
    if not ql:
        ql = query_tokens(query)
    best = 0.0
    for pth in changed_files.split(","):
        pth = pth.strip().lower()
        pl = set(TOKEN_RE.findall(pth))
        base = pth.replace("/", " ").replace(".", " ")
        pl |= set(TOKEN_RE.findall(base))
        if not pl:
            continue
        hit = sum(1 for t in ql if t in pl or any(t in x or x in t for x in pl))
        best = max(best, hit / len(ql))
    return best


def merge_baseline_order(find_uris: List[str], grep_uris: List[str]) -> List[str]:
    """find 结果在前保持语义序；grep 命中追加（去重）。"""
    out = list(find_uris)
    for u in grep_uris:
        if u not in out:
            out.append(u)
    return out


def rerank_pool(
    query: str,
    uris: List[str],
    path_weight: float = 0.55,
    title_weight: float = 0.45,
    hard_filter_paths: bool = False,
    min_path_score: float = 0.25,
) -> List[RankedMemory]:
    rows: List[RankedMemory] = []
    for i, uri in enumerate(uris):
        meta, title = ov_read(uri)
        cf = meta.get("changed_files", "")
        ps = path_score_from_changed_files(query, cf)
        ts = token_overlap_score(query, title + " " + meta.get("source_repo", ""))
        combined = path_weight * ps + title_weight * ts
        if hard_filter_paths and ps < min_path_score:
            continue
        rows.append(
            RankedMemory(
                uri=uri,
                rank_baseline=i + 1,
                rank_rerank=0,
                path_score=round(ps, 4),
                title_score=round(ts, 4),
                combined_score=round(combined, 4),
                changed_files=cf,
                memory_type=meta.get("memory_type", ""),
                title=title[:120],
            )
        )
    rows.sort(key=lambda r: (-r.combined_score, r.rank_baseline))
    for j, r in enumerate(rows, 1):
        r.rank_rerank = j
    return rows


def pick_grep_patterns(query: str, max_patterns: int = 3) -> List[str]:
    """优先组件/文件名形态 token（保留大小写：ov grep 默认区分大小写）。"""
    raw_tokens = TOKEN_RE.findall(query)
    seen: set = set()
    tokens: List[str] = []
    for t in raw_tokens:
        k = t.lower()
        if k in seen:
            continue
        seen.add(k)
        tokens.append(t)
    scored: List[Tuple[int, str]] = []
    for t in tokens:
        score = 0
        if "." in t:
            score += 3
        if "-" in t or "_" in t:
            score += 2
        if re.search(r"[A-Z]", t):
            score += 1
        if len(t) >= 4:
            score += 1
        scored.append((score, t))
    scored.sort(key=lambda x: (-x[0], -len(x[1])))
    out: List[str] = []
    for _, t in scored:
        if t not in out:
            out.append(t)
        if len(out) >= max_patterns:
            break
    return out or tokens[:max_patterns]


def main(argv: Optional[Sequence[str]] = None) -> int:
    ap = argparse.ArgumentParser(description="find + changed_files 消费侧重排")
    ap.add_argument("query", help="Agent 检索意图")
    ap.add_argument(
        "-u", "--uri",
        default="viking://user/default/memories/entities/",
        help="ov find / grep 作用域",
    )
    ap.add_argument("-n", "--limit", type=int, default=12, help="find 召回上限")
    ap.add_argument(
        "--grep-expand",
        action="store_true",
        help="强制 ov grep 扩候选（与 --fallback-grep 叠加）",
    )
    ap.add_argument(
        "--fallback-grep",
        action=argparse.BooleanOptionalAction,
        default=True,
        help="默认开：find 池<4 或 top 结果 path_score 全 0 时自动 grep",
    )
    ap.add_argument(
        "--hard-filter-paths",
        action="store_true",
        help="仅保留 path_score >= --min-path-score 的条目",
    )
    ap.add_argument("--min-path-score", type=float, default=0.25)
    ap.add_argument("--path-weight", type=float, default=0.55)
    ap.add_argument("--title-weight", type=float, default=0.45)
    ap.add_argument("--json", action="store_true", dest="as_json", help="机器可读 JSON")
    a = ap.parse_args(argv)

    find_uris = ov_find(a.query, a.uri, a.limit)
    grep_uris: List[str] = []
    need_grep = bool(a.grep_expand) or len(find_uris) < 4
    if not need_grep and a.fallback_grep and find_uris:
        probe = rerank_pool(a.query, find_uris)
        topn = probe[: min(5, len(probe))]
        if topn and all(r.path_score == 0.0 for r in topn):
            need_grep = True
    if need_grep:
        grep_uris = ov_grep_expand(a.uri, pick_grep_patterns(a.query))
    pool = merge_baseline_order(find_uris, grep_uris)
    ranked = rerank_pool(
        a.query,
        pool,
        path_weight=a.path_weight,
        title_weight=a.title_weight,
        hard_filter_paths=a.hard_filter_paths,
        min_path_score=a.min_path_score,
    )

    payload = {
        "query": a.query,
        "scope_uri": a.uri,
        "find_count": len(find_uris),
        "grep_expand_count": len(grep_uris),
        "pool_size": len(pool),
        "note": "消费层重排；非 OpenViking 内置过滤。overview 陈旧时请 reindex 子树或依赖 --grep-expand。",
        "baseline_uris": find_uris,
        "grep_uris": grep_uris,
        "reranked": [asdict(r) for r in ranked[: a.limit]],
    }
    if a.as_json:
        print(json.dumps(payload, ensure_ascii=False, indent=2))
    else:
        print(f"query={a.query!r} scope={a.uri}")
        print(f"find={len(find_uris)} grep_expand={len(grep_uris)} pool={len(pool)}")
        for r in ranked[: min(a.limit, 10)]:
            print(
                f"#{r.rank_rerank} (was #{r.rank_baseline}) "
                f"score={r.combined_score} path={r.path_score} "
                f"{r.uri.split('/')[-1]}"
            )
            if r.changed_files:
                print(f"    changed_files: {r.changed_files[:100]}")
    return 0


if __name__ == "__main__":
    sys.exit(main())
