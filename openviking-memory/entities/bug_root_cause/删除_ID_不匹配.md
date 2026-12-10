# 删除 ID 不匹配
在 planChange 中，`AppropriateTable.vue` 从所选行读取 `planDetailId`，而后端返回的是 `fundPlanDetailId`，因此删除操作发送 `[null]`，该行仍然存在。

## 根本原因
- `src/views/supervision/unblock/planChange/detail.vue:92` 通过 `v-bind="planChangeTableApis"` 绑定 `<AppropriateTable>`。
- `AppropriateTable.vue` 通过 `selection.map(item => item.planDetailId)` 构建删除 ID（在 66-67 行的 git diff 中可见）；后端字段是 `fundPlanDetailId`（`FundPlanDetail::getFundPlanDetailId`），因此映射出的值为 undefined，并被序列化为 `[null]`。
- `FundPlanDetailServiceImpl.deleteByIds`（第 196 行）仅在列表为 null 或空时返回 false；包含 null 的列表非空，因此 `in(fundPlanDetailId, [null])` 不匹配任何内容，以 HTTP 200 返回 true，而该行仍然存在。

## planChange 表格配置
- `planChangeTableApis` 位于 detail.vue:210-219：buildUrl 为 `/prefund/regBuild/selectListByFundPlanChange`，mainId 为 `fundPlanChangeId`，saveUrl 为 `/prefund/changedetail/update`，addTableUrl 为 `/prefund/changedetail/add`，listUrl 为 `/prefund/changedetail/page`。
- 后端删除是 soft delete，会将 `theState` 设置为 `DataConstants.TheState.DELETED`。

## 验证记录
- 根本原因是通过源码静态分析确定的；由于 agent-browser CLI 两次各挂起 120s，放弃在 UAT（http://localhost:8103）上进行浏览器复现。
- 在会话 bug7312 中，正在基于 `plan/TEMPLATE.md` 编写修复计划；本次会话未应用任何代码修复。

<!-- MEMORY_FIELDS
{
  "category": "bug_root_cause",
  "name": "delete_id_mismatch",
  "source_extraction_id": "4b57689647934eb3849cacf632d0fe6c",
  "version": 1,
  "memory_type": "entities"
}
-->