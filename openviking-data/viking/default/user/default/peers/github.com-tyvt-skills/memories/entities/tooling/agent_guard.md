# agent-guard
agent-guard 是限制 grep 调用范围的门禁，要求检索路径明确并尽量缩小到模块目录。

## 触发条件
- 拒绝 path 未指定或指向工作区根的 grep。

## 规避方式
- 把 path 缩到 `src/views/<模块>`，include 只写一个 glob；目标目录不明时先用 `mcp__openviking__search(mode=context, detail=abstract)` 定位。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "tooling",
  "name": "agent_guard",
  "source_extraction_id": "5dc79f2c0cfc41d7bd6d38cf941fba69",
  "version": 1,
  "memory_type": "entities"
}
-->