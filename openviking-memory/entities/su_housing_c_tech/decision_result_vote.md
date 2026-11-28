---
audit_status: invalid
last_checked: 2026-11-28T08:19:36+08:00
verdict_note: 记忆称 DecisionResult.vue 仅存 pages_vote、无 pages_owner 副本；实测苏住房C zhi2-mobile-shimin 存在 pages_owner/decision/common/DecisionResult.vue，i淮安H5 亦有多份 pages_owner 副本，描述与现状矛盾。
---
# DecisionResult.vue 仅存于 pages_vote 分包
DecisionResult.vue 共 4 个实例，均位于 pages_vote 分包下的 elect 与 decision 子目录。

## 路由归属
- 不存在 pages_owner/decision 或 pages_owner/elect 副本
- 路由统一在 pages.json 注册于 pages_vote 子包

## 实例清单
- src/pages_vote/elect/DecisionResult.vue
- src/pages_vote/decision/common/DecisionResult.vue
- src/pages_vote/decision/optional/DecisionResult.vue
- src/pages_vote/decision/sort/DecisionResult.vue

## 验证与归属
- 验证：extracted source=cursor session=8beda612-b3d4-49c5-a91a-d11ab5dc10bc
- 所属项目：苏住房C/zhi2-mobile-shimin
- 代码基线：none

<!-- MEMORY_FIELDS
{
  "category": "su_housing_c_tech",
  "name": "decision_result_vote",
  "source_extraction_id": "4f9fafcde30a44d79d3bdf239b563b9b",
  "version": 1,
  "memory_type": "entities"
}
-->