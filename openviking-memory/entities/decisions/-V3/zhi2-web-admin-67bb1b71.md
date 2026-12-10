---
decision_id: -V3/zhi2-web-admin-67bb1b71
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 67bb1b719297a0c60e723639f0e380c6167ed8d3
created: 2026-11-06
dedup_key: 725a4bc3c19563d6
---

# fix(todo): 预售许可市级审核待办精确落到审核页（禅道 #6313）



市级审核（一审/二审）、三审等后续阶段的待办任务，因后端 menuRoutes 无法区分
阶段（初审/复审/终审等菜单 BUS_CODE/FLOW_BUS_CODE 多为空，匹配不到），
统一候选表按「审批页启发式」只能落到第一个匹配项——「预售许可受理」页，
而受理页 node-type=taskAccept 只放受理按钮，导致「市级审核」待办进来后
看不到审核按钮。

改为按待办任务名（BPMN 用户任务名，如「市级审核（一审）」=taskReview1）
把待办精确落到对应阶段详情组件（复审页 node-type=taskReview，允许
taskReview1/2/taskFinalAudit）。该阶段菜单未授权时返回 null 回退原链路，不越权。

- todoRouteRegistry.js 新增 TODO_STAGE_COMPONENT_BY_TASK_NAME + getTodoStageComponent
- ruoyi.js resolveTodoTaskNavigation 前置阶段精确解析
- 补充 #6313 单元用例（共 18 项全通过）

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->