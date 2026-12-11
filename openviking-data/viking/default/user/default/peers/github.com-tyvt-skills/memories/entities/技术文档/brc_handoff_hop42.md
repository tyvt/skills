# bug_root_cause消费层与小批提取 hop42 历史状态
这是 github.com-tyvt-skills 的 bug_root_cause 消费层与小批提取链路在 hop42 及相邻 hop41/hop40 的排队、glob 与交接历史记录。

## 队列与验证
- hop42（2026-12-10）`ov observer queue` healthy but busy：ContentWrite 8853 pending/8 in progress（processed 550,total 9411）；TOTAL 8900 pending/19 in progress（processed 10480,total 19399）；Embedding 47/2、Semantic 0/3、AddResource 0/2、Reindex 0/1、SessionCommit 0/3（processed 7450,requeued 7349,total 7453）、Semantic-Nodes 2660/8；errors 0。
- hop42 `ov reindex viking://user/default/memories/entities/bug_root_cause/` 仍 CONFLICT；MCP glob 17 个 `.md`，低于 ≥20，7 个 URI 未出现，extract 无法运行。
- hop42 完成判定未满足：7 条写入未确认，verify_written=0，find 改善未确认，`changed_files_ab.py` 未执行。

## 相邻历史
- hop41 MCP glob 统计 18 个 `.md`，包括 `删除_ID_不匹配.md` 和 `estate-manage/data-property-2aea534b-bug_root_cause.md`。
- hop40 MCP 写入探针向 `viking://user/default/resources/_probe-hop40.md` 写入 11 字节，并触发语义与向量索引排队；backlog 持续。

## 交接排程
- hop42 交接文档创建先被 orchestrator-gate 拦截（需先用 todo_write 列计划），列计划后成功。
- hop42 排定 hop43：DTSTART=20261210T195428，target=new_once，≤30 秒。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "技术文档",
  "name": "brc_handoff_hop42",
  "source_extraction_id": "bbd8107f31c745c1bbf7f806affa2bdf",
  "version": 1,
  "memory_type": "entities"
}
-->