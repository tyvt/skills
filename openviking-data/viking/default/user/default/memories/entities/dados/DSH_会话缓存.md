# DSH 会话缓存
目录 `C:/Users/Administrator/.dsh/storages/session_projcache/sessions` 保存用于项目用量审计的会话 JSON。

## 位置
- `HOME=C:/Users/Administrator`，项目 `tyvt_skills` 位于 `D:\repository\skills`。
- 每个 `session-<uuid>.json` 文件都有顶层键 `version` 和 `record`。

## 记录结构
- `record` 包含 `identity` 和 `rows`；`rows` 按 `ver`、`seq` 和 `val` 对字段进行分组。
- `rows` 中存在的行包括 `turnBoundary`、`sessionStats`、`contextActivity`、`tokenUsage`、`contextPressure`、`title`、`modelSelection`、`workingDirectory`、`todos`、`plan` 和 `sessionListMetadata`。
- `tokenUsage` 包含 `totals`（`uncachedInputTokens`、`outputTokens`、`cacheReadTokens`、`cacheWriteTokens`）以及每个 turn/step 的最近用量。
- `contextActivity.days` 按天记录 tokens、requests、按提供方/模型划分的成本、turns 和工具调用。
- 2026-12-11 起 projection cache 不再包含 `skills` 字段（schema 变更）；统计 skill 调用改从原始会话日志 `~/.dsh/sessions` 获取。

## 标题渲染
- CJK 标题在终端中显示为 mojibake，但字节是正确的；通过 latin-1/cp1252 转换为 utf-8/gbk/gb18030 会失败。
- 修正方式是以 UTF-8 输出编码重新执行，不转换数据。

<!-- MEMORY_FIELDS
{
  "category": "dados",
  "name": "dsh_session_cache",
  "source_extraction_id": "4e9de2d073454edc9312d480d68d70e3",
  "version": 2,
  "memory_type": "entities"
}
-->