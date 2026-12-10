# Agent Guard（记录）
agent-guard 是 peer 环境中的 guard 组件。

## 漂移检查
- exploration-drift 仅 warn，并且只记录 accounting。

## 验证循环
- verify-loop 使用 agentBrowserMax 12 和 Start-Sleep 5，按 session 累积且不 reset。
- 在 2026-11-24，它从 block 降级为 warn。
- 该变更需要一次 web restart 才能在新 sessions 中生效。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "software_tool",
  "name": "agent_guard",
  "source_extraction_id": "e2f409bd407d469e808bee653001c5b7",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "software_tool",
  "name": "agent_guard",
  "source_extraction_id": "e2f409bd407d469e808bee653001c5b7",
  "version": 1,
  "memory_type": "entities"
}
-->