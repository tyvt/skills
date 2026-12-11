#!/usr/bin/env python3
"""消费层共享：ov find 输出解析、changed_files 路径重排。"""
from __future__ import annotations

import re
import subprocess
from typing import List, Tuple

NARROW_SCOPE = "viking://user/default/memories/entities/bug_root_cause/"
WIDE_SCOPE = "viking://user/default/memories/entities/"
URI_MD_RE = re.compile(r"(viking://user/default/memories/entities/[^\s]+\.md)")
WRAP_URI_RE = re.compile(
    r"(viking://user/default/memories/entities/[^\n]*?)\n\s+([^\n\s]+\.md)\b",
)


def normalize_find_stdout(stdout: str) -> str:
    text = stdout or ""
    cut = len(text)
    for mk in ("Ranked by relevance", "results"):
        pos = text.find(mk)
        if pos != -1:
            cut = min(cut, pos)
    if cut < len(text):
        text = text[cut:]
    return WRAP_URI_RE.sub(r"\1\2", text)


def parse_uris_from_find_text(text: str) -> List[str]:
    uris: List[str] = []
    for m in URI_MD_RE.finditer(text):
        u = m.group(1).strip()
        if ".overview.md" in u or u in uris:
            continue
        uris.append(u)
    return uris


def parse_uris_from_find_json(stdout: str) -> List[str]:
    """ov find -o json → result.memories[].uri（与 CLI 文本表格解耦）。"""
    raw = stdout or ""
    i = raw.find("{")
    if i < 0:
        return []
    try:
        import json

        data = json.loads(raw[i:])
    except json.JSONDecodeError:
        return []
    if not data.get("ok", True) and data.get("error"):
        return []
    result = data.get("result") or {}
    memories = result.get("memories") or []
    uris: List[str] = []
    for m in memories:
        if not isinstance(m, dict):
            continue
        u = (m.get("uri") or "").strip()
        if not u or ".overview.md" in u or u in uris:
            continue
        uris.append(u)
    return uris


def ov_find_cli(
    query: str,
    scope_uri: str = NARROW_SCOPE,
    limit: int = 15,
    timeout: int = 120,
) -> Tuple[List[str], int, str]:
    """返回 (uris, returncode, stderr_tail)。ov 非零时不抛错，由调用方决定是否 ABSENT。"""
    cmd = ["ov", "find", query, "-u", scope_uri, "-n", str(limit), "-o", "json"]
    try:
        p = subprocess.run(
            cmd,
            capture_output=True,
            text=True,
            encoding="utf-8",
            errors="replace",
            timeout=timeout,
        )
    except subprocess.TimeoutExpired:
        return [], -1, "timeout"
    uris = parse_uris_from_find_json(p.stdout or "")
    if not uris and p.returncode == 0:
        text = normalize_find_stdout(p.stdout or "")
        uris = parse_uris_from_find_text(text)
    return uris, p.returncode, (p.stderr or "")[-300:]


def parse_memory_frontmatter(text: str) -> Tuple[dict, str]:
    meta: dict = {}
    body = text or ""
    m = re.match(r"---\n(.*?)\n---", body, re.S)
    if m:
        for line in m.group(1).splitlines():
            if ":" in line:
                k, v = line.split(":", 1)
                meta[k.strip()] = v.strip()
        body = body[m.end() :]
    title_m = re.search(r"^#\s+(.+)", body.lstrip(), re.M)
    if title_m:
        meta["_title"] = title_m.group(1).strip()
    return meta, body


def ov_read_meta(uri: str, timeout: int = 60) -> dict:
    try:
        p = subprocess.run(
            ["ov", "read", uri],
            capture_output=True,
            text=True,
            encoding="utf-8",
            errors="replace",
            timeout=timeout,
        )
    except subprocess.TimeoutExpired:
        return {"_error": "timeout"}
    if p.returncode != 0:
        return {"_error": f"rc={p.returncode}"}
    meta, _ = parse_memory_frontmatter(p.stdout or "")
    return meta


def token_overlap_bonus(query: str, text: str) -> float:
    if not text:
        return 0.0
    ql = set(re.findall(r"[a-zA-Z0-9_]{3,}", query.lower()))
    if not ql:
        return 0.0
    tl = set(re.findall(r"[a-zA-Z0-9_]{3,}", (text or "").lower()))
    return len(ql & tl) / len(ql)


def path_bonus(query: str, changed_files: str) -> float:
    if not changed_files:
        return 0.0
    ql = set(re.findall(r"[a-zA-Z0-9_]{3,}", query.lower()))
    if not ql:
        return 0.0
    best = 0.0
    for pth in changed_files.split(","):
        pl = set(re.findall(r"[a-zA-Z0-9_]{3,}", pth.strip().lower()))
        best = max(best, len(ql & pl) / len(ql))
    return best


def sort_key_baseline_rank(
    baseline_rank: int,
    path_b: float,
    title_b: float,
    path_weight: float = 10.0,
    title_weight: float = 5.0,
) -> float:
    return baseline_rank - path_b * path_weight - title_b * title_weight
