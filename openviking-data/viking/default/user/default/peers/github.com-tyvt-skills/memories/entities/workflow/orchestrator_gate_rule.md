# 编排器-gate 计划规则
github.com-tyvt-skills 要求任何编码或样式改动落盘前先用 todo_write 制定明确计划，否则编排器-gate 会拦截写入或编辑。

## 规则范围
- 适用于首次写入磁盘前的全部编码或样式改动，覆盖所有项目和任何 cwd；无项目或目录豁免，不限于 skills 仓库白名单。
- 计划必须用 todo_write 创建，列出本轮要改的文件和步骤；每个待办含 content 和 status，多步改动标 in_progress 或 pending。

## 门禁行为与恢复
- 首次无计划写入时，编排器-gate 报「编码/样式改动必须先出计划，再落盘」并提示 `todo_write {todos:[...]}`；无 todo_write 计划时直接改动被软编排约束拒绝。
- 仅修改计划交接文档、未改动仓库生产代码时 build-gate 不适用。
- 先创建 todo_write 计划再重试原写入或编辑即可通过，此前多次成功让工作继续；不要因门禁错误放弃落盘，通过计划门后继续原目标（如写入交接文档后排程下一跳）。

## 已记录拦截事件
- hop42、hop83、hop115 的交接文档写入因缺计划被拦截，补计划后继续。
- 2026-12-10：hop135 会话写 hop134 交接文档因缺计划被拒；hop146 会话写 bug_root_cause消费层与小批提取交接文档被 编排器-gate 拦截；hop150 会话同类写入再次被拦截，补 todo_write 计划后写 D:\plan\skills\HANDOFF-CHAIN-bug_root_cause消费层与小批提取-hop150-20261210-2251.md 并创建 hop151 排程；写 D:\plan\skills\HANDOFF-CHAIN-bug_root_cause消费层与小批提取-hop153-20261210-2256.md 因缺计划被拦截。
- 2026-12-11：写 D:\plan\skills\HANDOFF-CHAIN-bug_root_cause消费层与小批提取-hop196-20261211-0016.md 因缺计划被拦截；hop4（skill-ab-redesign）写 D:\plan\skills\HANDOFF-CHAIN-skill-ab-redesign-hop4-20261211-1707.md 因未先列 todo_write 计划被拦截，补列计划后重试成功落盘；hop5（skill-ab-redesign）写 D:\plan\skills\HANDOFF-CHAIN-skill-ab-redesign-hop5-20261211-171219.md 因缺计划被拦截。
- 2026-12-11：多仓库记忆提取管道链路 hop9、hop24、hop27、hop30 分别写 D:\plan\skills\HANDOFF-CHAIN-多仓库记忆提取管道-hop9-20261211-1837.md、D:\plan\skills\HANDOFF-CHAIN-多仓库记忆提取管道-hop24-20261211-2000.md、D:\plan\skills\HANDOFF-CHAIN-多仓库记忆提取管道-hop27-20261211-2006.md、D:\plan\skills\HANDOFF-CHAIN-多仓库记忆提取管道-hop30-20261211-2019.md 时均因缺计划被拦截；hop30 补列 4 项待办（2 pending、1 in_progress、1 completed）后重试成功创建文件；hop32 会话写 D:\plan\skills\HANDOFF-CHAIN-多仓库记忆提取管道-hop32-20261211-202539.md 因缺计划被拦截。
- 2026-12-12：多仓库记忆提取管道扩仓 hop23 写 D:\plan\skills\HANDOFF-CHAIN-多仓库记忆提取管道扩仓-hop23-20261212-1427.md 因缺 todo_write 计划被拦截，提示须先用 todo_write 列出本轮要改文件与步骤再重试。

<!-- MEMORY_FIELDS
{
  "category": "workflow",
  "name": "orchestrator_gate_rule",
  "source_extraction_id": "ae9aa7ac39a84b2e86116d28af6207ea",
  "peer_id": "github.com-tyvt-skills",
  "version": 17,
  "memory_type": "entities"
}
-->