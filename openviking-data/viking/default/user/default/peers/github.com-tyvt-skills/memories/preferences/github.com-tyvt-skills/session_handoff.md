
- 当 P0 交接指令被注入任务时，在继续执行前先加载 session-handoff skill。
- 任务完成时，用该 skill 的 9 节文档结构记录一份精简的完成交接。
- 若第 4 节「未完成项」为空，则终止交接链，不再排定下一跳。
- 交接文档保存在 D:/plan/skills/ 下，命名为 HANDOFF-CHAIN-<Task>-hop<N>-<timestamp>.md。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "session_handoff",
  "source_extraction_id": "7ddb547351964d9aaf70b9c2c65dbcda",
  "version": 1,
  "memory_type": "preferences"
}
-->