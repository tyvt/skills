---
audit_status: valid
last_checked: 2026-11-28T07:50:19+08:00
verdict_note: 工作流偏好记忆：仅未完成项清空才终止交接、不设maxHops，与现行AGENTS.md交接规则一致，无幻觉/隐私违规。
---

- 仅在交接文档的未完成/待办节为空时才结束交接链：所有待办完成才报告链路终止且不再排下一跳，与跳数或 maxHops 无关。
- 每一跳先读交接目标、已完成项、待办和约束，只执行未完成项，绝不重跑已标记完成的项。
- 完成一跳后更新交接文档的验证状态、清理临时脚本和后台进程，并明确说明是否排定下一跳。
- 提交后从独立连接核对数据库工作（按日合计、精度、未触及区间），而不是只信任事务内的结果。


<!-- MEMORY_FIELDS
{
  "user": "deepseek-harness-default-workspace",
  "topic": "chain_hop_workflow",
  "source_extraction_id": "c3c4847bc5dd44d3b75da70633727d1f",
  "version": 1,
  "memory_type": "preferences"
}
-->