# agent_recall_rerank.py
scripts/memory-pipeline/agent_recall_rerank.py 是面向 Agent 的召回消费 CLI，默认在 bug_root_cause 窄域工作。

## 命令与流程
- `python agent_recall_rerank.py "<意图>" --json` 生成 uris_top 后再用 mcp read 读取。
- `--wide --json` 会扩大到全 entities/ 范围，容易出现 SCOPE_GAP。
- 脚本提示先 `mcp__openviking__read uris_top`，再用语义检索补充。

## 使用边界
- 当前策略是用 skill openviking-recall-consumer 配合 CLI，不再堆离线 A/B。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "脚本",
  "name": "agent_recall_rerank",
  "source_extraction_id": "afa60056817a4265993edac1b932f133",
  "version": 1,
  "memory_type": "entities"
}
-->