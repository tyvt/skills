# Summary
On 2026-12-10, the peer required writeback without MEMORY_FIELDS, API content writes with wait=False, and final batched vectors_only reindex; product names, identifiers, code, paths, commands, and existing mojibake bytes were to remain unchanged. API writes to sessions/ subtrees or URIs containing non-ASCII characters were expected to return 400, so those files had to be edited directly in the live store under ...\user\default\<rel_path> after existence checks and .bak creation; whole-tree reindex could stop early on a cursor and had to use batches.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: ...- 按 AGENTS.md P0：链式 prompt 不设 maxHops，链路终止只看第4节清空与否。
- 写回形态：发**不含** MEMORY_FIELDS 的正文；API 用 `wait=False`（逐 URI）；末尾统一 reindex。
- 产品名/标识符/代码/路径/命令/既有 mojibake 字节**原样保留**，只译自然语言。
- **API 写保护**：`sessions/` 子树 + URI 含非 ASCII → `/content/write` 400，必须磁盘直改 live store `...\user\default\<rel_path>`；改前比对磁盘内容、os.walk 确认存在、写 .bak。
- reindex `vectors_only` 安全；whole-tree 会 cursor 早停，分批。...

<!-- MEMORY_FIELDS
{
  "event_name": "writeback_constraints_set",
  "goal": "Define writeback rules",
  "summary": "On 2026-12-10, the peer required writeback without MEMORY_FIELDS, API content writes with wait=False, and final batched vectors_only reindex; product names, identifiers, code, paths, commands, and existing mojibake bytes were to remain unchanged. API writes to sessions/ subtrees or URIs containing non-ASCII characters were expected to return 400, so those files had to be edited directly in the live store under ...\\user\\default\\<rel_path> after existence checks and .bak creation; whole-tree reindex could stop early on a cursor and had to use batches.",
  "ranges": "23-25",
  "source_extraction_id": "59ffd1848e7e4fabbaa336e921a3beda",
  "version": 1,
  "memory_type": "events"
}
-->