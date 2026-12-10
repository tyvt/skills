# 记录 fix(build): use memory-based heap sizing instead of CI low-memory cap（记录）

---
decision_id: -2-0/zhi2-web-admin-c7a0d516
source_repo: 产品2.0/zhi2-web-admin
commit_sha: c7a0d516d2a43f7e610c0aa116c7e6c6b650a240
created: 2026-09-07
dedup_key: 8be4f991e0952440
---

# fix(build): use memory-based heap sizing instead of CI low-memory cap

决策背景：命中决策信号 instead of。

Remove unconditional CI low-memory mode and resolve heap size from
NODE_HEAP_SIZE, NODE_OPTIONS, or system memory to prevent Vite OOM.

Co-authored-by: Cursor <cursoragent@cursor.com>

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->