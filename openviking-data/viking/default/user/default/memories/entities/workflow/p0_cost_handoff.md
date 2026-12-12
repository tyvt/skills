# P0 成本交接
用于在成本压力下延续较长禅道工作会话的 P0 交接工作流。

## 交接边界
- 边界动作是记录精确时间、写 9 节交接文档并重新计算新的 DTSTART。
- 约 15 秒后排下一跳，核验新会话出现在 DSH 会话列表顶部，并停止当前会话。
- 该边界于 2026-11-30 首次应用，2026-12-01、2026-12-03、2026-12-04、2026-12-10、2026-12-12 再次执行。
- 2026-12-01「核验新会话置顶」无法执行：工具集无查询/纠正能力，`ops_discover_tools` 也未找到匹配工具。

## 关系与审计
- 该工作流与 dsh-cost-meter、agent-cost-hygiene 同属一批成本优化。
- 2026-11-29T11:43:02+08:00 的审计有效：描述与当时 skills 目录的成本计量和 skill 文档一致，无矛盾证据。

<!-- MEMORY_FIELDS
{
  "category": "workflow",
  "name": "p0_cost_handoff",
  "source_extraction_id": "f6bbcc27ec674959bc8dc45e4232e112",
  "version": 4,
  "memory_type": "entities"
}
-->