# orchestrator-gate
orchestrator-gate 是对连续检索和首次落盘改动进行拦截的编排门禁。

## 检索拦截
- 2026-12-11 连续 5 次 grep 后触发 orchestrator-gate；同类对象批量任务需改用 spawn_teammate、workflow 或 orchestrate {op:"full"}，计数会重置但继续单发会再次累计拦截。

## 写入拦截
- 在任意项目、任意 cwd 下首次落盘改动（含 $env:TEMP 临时脚本）前都要求先 todo_write 列出计划，否则拦截写入；2026-12-11 hop20 写监控脚本时触发。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "tooling",
  "name": "orchestrator_gate",
  "source_extraction_id": "5dc79f2c0cfc41d7bd6d38cf941fba69",
  "version": 1,
  "memory_type": "entities"
}
-->