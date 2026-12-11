# bug_root_cause消费层与小批提取 hop3 交接
这是 github.com-tyvt-skills 在 2026-12-10 确认子树 reindex/索引锁为写入 busy 根因、完成四锚点验收并列出待写清单的交接记录。

## 根因与验收
- 根因确认：写入 busy 并非仅由队列 pending 造成，而是子树 reindex/索引锁；经 MCP 的 probe write 同样报 `resource is busy`，reindex 会锁定整个 `bug_root_cause/` 子树。
- 验收（scope=`bug_root_cause/`，4 锚点）：find 1/4、rerank 4/4，与 hop2 的「rerank 4/4 find 1/4」一致。
- scoped 脚本验收结果 find 1/4、rerank 4/4；build 未执行。

## 未完成事项
- 待写 7 条（dry-run 顺序）：太仓一网通办H5、惠山二期H5、无锡市区小程序嵌入H5/…、苏住房C/zhi2-mobile-shimin、苏住房防汛C端、苏州市房地产检测V3后端仓库、苏州市房地产监测V3。
- 子树解锁后执行写入，并运行 `ov reindex viking://user/default/memories/entities/bug_root_cause/ --mode semantic_and_vectors --wait false`。

## 已知坑与禁止重做
- 禁止 141 仓全量 / 405 retrofit。
- reindex 期间 `bug_root_cause/` 整子树 write 锁；`ov overview` 滞后于 `glob`。
- 勿在锁定期轮询 8 分钟等 pending（无效）。

## 新会话第一步
- 读本文件 §5，回报目标与 §4 未完成事项；用 `ov write`/`mcp write` 探针子树是否仍 busy。
- 若已解锁：运行 `extract_decisions.py --cat bug_root_cause --limit 7`，要求 verify_failed=0，后台 reindex，并做 glob 与 find/rerank 验收。
- 若仍 busy：查 `ov task list` 与 reindex 状态，记录 stderr，短间隔排程续跑，不写生产代码。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "技术文档",
  "name": "brc_handoff_hop3",
  "source_extraction_id": "4496ed77971a427e9c410fcfa3256e4a",
  "version": 1,
  "memory_type": "entities"
}
-->