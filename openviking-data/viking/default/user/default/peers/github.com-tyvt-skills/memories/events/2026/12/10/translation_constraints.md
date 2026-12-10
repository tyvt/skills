# Summary
On 2026-12-10, the user decided that during the memory Chinese-ization product names, identifiers, code, paths, commands, branch names, and version numbers must be kept unchanged and only natural language translated. Translation batches were limited to at most 20 items to avoid output drift. Write-back was to send body text without MEMORY_FIELDS using API wait=False per URI, followed by a batched vectors_only reindex, and because /content/write returns 400 for the sessions subtree or non-ASCII URIs, those had to be edited directly on disk in the live store.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: ...- 按 AGENTS.md P0：链式 prompt **不设 maxHops**，链路终止只看第 4 节清空与否，与跳数无关。
- 写回形态：发**不含** MEMORY_FIELDS 的正文；API 用 `wait=False`（逐 URI）；末尾统一 reindex。
- 产品名/标识符/代码/路径/命令/既有 mojibake 字节**原样保留**，只译自然语言。
- **API 写保护**：sessions/ 子树 + URI 含非 ASCII → `/content/write` 400，必须磁盘直改 live store `...\user\default\<rel_path>`；ov_apply_trans.py 已自动分流。
- reindex `vectors_only` 安全；whole-tree 会 cursor 早停，分批。
- **≤20/批**：translate 批次大小上限，避免单次 completion 过长失真。
- 首次 on-disk 写会被 orchestrator-gate 拦，须先 `todo_write` 列出计划再重试写；...

<!-- MEMORY_FIELDS
{
  "event_name": "translation_constraints",
  "goal": "Set translation write-back rules",
  "summary": "On 2026-12-10, the user decided that during the memory Chinese-ization product names, identifiers, code, paths, commands, branch names, and version numbers must be kept unchanged and only natural language translated. Translation batches were limited to at most 20 items to avoid output drift. Write-back was to send body text without MEMORY_FIELDS using API wait=False per URI, followed by a batched vectors_only reindex, and because /content/write returns 400 for the sessions subtree or non-ASCII URIs, those had to be edited directly on disk in the live store.",
  "ranges": "20-23",
  "source_extraction_id": "1ca4fb6848b94f509a0c2d322d1d675b",
  "version": 1,
  "memory_type": "events"
}
-->