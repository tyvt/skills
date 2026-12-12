# dsh-plan-gate 计划审批硬门
DSH 工作区要求任何 edit/write 前必须有已审核且经用户人工确认的计划，偏离已批准计划的修改须先补充计划并审批。

## 硬性要求
- 任何 edit/write 操作前，必须存在已审核（plan_review）并经用户人工确认的计划。
- 偏离已批准计划的修复禁止直接 edit/write，须先补计划审批（dsh-plan-gate 硬门）。

## 补充计划流程
- 先写补充计划，经 plan_review 直连桥接送审。
- 由用户人工确认后回填 sha256 与 human_confirmed，方可 edit/write。
- 已批准计划带 approved_sha256、版本号（如 v1）和 human_confirmed 标记。

<!-- MEMORY_FIELDS
{
  "category": "工作流与执行环境",
  "name": "plan_gate",
  "source_extraction_id": "edd35e7639b94c30aa5349dd88b5a624",
  "version": 1,
  "memory_type": "entities"
}
-->