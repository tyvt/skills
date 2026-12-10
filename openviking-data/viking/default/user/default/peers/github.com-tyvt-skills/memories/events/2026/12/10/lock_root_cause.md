# 摘要
On 2026-12-10, the hop=3 handoff identified the root cause as a subtree reindex/index lock rather than pending writes alone; a probe write through MCP also reported `resource is busy`, and reindex was known to lock the whole `bug_root_cause/` subtree.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: ...- 验收（scope=`bug_root_cause/`，4 锚点）：**find 1/4，rerank 4/4**（与 hop2「rerank 4/4 find 1/4」一致）。
- 根因确认：非队列 pending  alone，而为子树 reindex/索引锁（probe write MCP 同报 busy）。

## 未完成

1. 待写 7 条（dry-run 顺序）：太仓一网通办H5、惠山二期H5、无锡市区小程序嵌入H5/…、苏住房C/zhi2-mobile-shimin、苏住房防汛C端、苏州市房地产检测V3后端仓库、苏州市房地产监测V3。
2. 子树解锁后执行写入 + `ov reindex viking://user/default/memories/entities/bug_root_cause/ --mode semantic_and_vectors --wait false`。...
...
**user [peer=github.com-tyvt-skills]**: ...scoped 脚本验收 find 1/4 rerank 4/4。
- build 未执行。

## 已知坑与禁止重做

- **禁止** 141 仓全量 / 405 retrofit。
- reindex 期间 `bug_root_cause/` **整子树 write 锁**；`ov overview` 滞后于 `glob`。
- 勿在锁定期轮询 8 分钟等 pending（无效）。

## 新会话第一步

1. 读本文件 §5；回报目标 + §4 未完成。
2. `ov write`/`mcp write` 探针子树是否仍 busy；若已解锁：`extract_decisions.py --cat bug_root_cause --limit 7`，verify_failed=0，后台 reindex，glob 与 find/rerank 验收。
3. 仍 busy：查 `ov task list` 与 reindex 状态，记录 stderr，短间隔排程续跑，不写生产代码。


<!-- MEMORY_FIELDS
{
  "event_name": "lock_root_cause",
  "goal": "confirm lock root cause",
  "summary": "On 2026-12-10, the hop=3 handoff identified the root cause as a subtree reindex/index lock rather than pending writes alone; a probe write through MCP also reported `resource is busy`, and reindex was known to lock the whole `bug_root_cause/` subtree.",
  "ranges": "6-8,13-15",
  "source_extraction_id": "dcb8fa0b6b8042968028f6322cb50683",
  "version": 1,
  "memory_type": "events"
}
-->