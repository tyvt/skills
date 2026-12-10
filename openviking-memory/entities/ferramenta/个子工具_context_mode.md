# context-mode（实体记录）
context-mode 是一个上下文优化工具，包含 11 个子工具，用于执行代码、索引和搜索内容。

## 执行与索引
- `ctx_execute` 在隔离的子进程中运行代码（`javascript`、`shell`、`typescript`、`python`）；检测到 Bun 时，JS/TS 会快 3 到 5 倍。
- `ctx_execute_file` 将文件读取到 `FILE_CONTENT` 并对其执行代码；只有 `console.log` 会进入对话。
- `ctx_index` 和 `ctx_fetch_and_index` 将内容索引到 BM25/FTS5 索引库；后者会将 HTML 转换为 markdown，并按键索引 JSON。
- `ctx_batch_execute` 在一次调用中运行多个命令，对输出进行索引，并可通过查询返回片段。

## 搜索与诊断
- `ctx_search` 使用并行匹配器搜索统一索引库，包括 Porter 词干提取。
- `ctx_stats` 显示用量统计；`ctx_doctor` 使用 `[OK]`/`[FAIL]`/`[WARN]` 状态诊断安装情况。
- `ctx_upgrade` 返回一个可在 shell 中执行的命令；`ctx_insight` 在浏览器中打开 Insight 面板。
- `ctx_purge` 会永久删除已索引内容，并要求 `confirm:true` 且恰好指定一个范围。

## 调用与注意事项
- 调用时传入 `tool=<nome>` 和 `arguments=<objeto>`；省略 `tool` 会列出子工具。
- `ctx_search` 只有在内容索引后才可用；如果索引库为空，它会建议先使用 `ctx_batch_execute`、`ctx_fetch_and_index` 或 `ctx_index`。
- 截至 2026-12-10，安装的版本为 v1.0.169，v2.2.11 可用。

<!-- MEMORY_FIELDS
{
  "category": "ferramenta",
  "name": "context_mode",
  "source_extraction_id": "fe24d887fe5342169556eb7cb71eb47a",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "category": "ferramenta",
  "name": "context_mode",
  "source_extraction_id": "fe24d887fe5342169556eb7cb71eb47a",
  "version": 1,
  "memory_type": "entities"
}
-->