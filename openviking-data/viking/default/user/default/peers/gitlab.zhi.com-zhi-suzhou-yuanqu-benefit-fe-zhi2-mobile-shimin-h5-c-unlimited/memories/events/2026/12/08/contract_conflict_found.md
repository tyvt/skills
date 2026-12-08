# Summary
On 2026-12-08, the handoff recorded a contract conflict: frontend mapApplyRow reads maintenanceApplyNo as id, maintenanceName as applyName, sortName as objectType, facilityName as objectName, displayState as status, and applyTime or createTime as applyTime; fetchProjectApplyList reads res?.data or res?.rows, and apply-list.vue builds itemList from row.id and row.applyName, so the new VO must preserve these keys or expose matching keys instead of only using applyNo/applyName/objectType/objectName.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...68 | - **VO 字段契约冲突（事实 8）**：务必对齐前端 `mapApplyRow`，勿照抄 hop4 建议的 applyNo/applyName/objectType/objectName。...
...
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...java`、`api/repair/domain/TMfProyprojectRangeVo.java`。
26 |   8. **契约冲突（重要）**：前端 `src/pages_sinking_fund/api.js:205-214` 的 `mapApplyRow` 读的是**维修原始字段名**：`row.maintenanceApplyNo→id`、`row.maintenanceName→applyName`、`row.sortName→objectType`、`row.facilityName→objectName`、`row.displayState→status`、`row.applyTime||row.createTime→applyTime`；`fetchProjectApplyList`(:236-243) 取 `res?.data || res?.rows`。而 hop4 文档第 5 节建议的 VO 字段 `applyNo/applyName/objectType/objectName` 与前端不匹配 → **hop6 设计 VO 必须用原始字段名**（maintenanceApplyNo/maintenanceName/sortName/facilityName/displayState/applyTime），或同时在 Feign/Controller 映射时保留原名，否则卡片空白。apply-list.vue:86 `itemList` 用 `row.id`(=maintenanceApplyNo)+`row.applyName`。
27 |
28 | ## 未完成
29 | 1. **后端新接口（核心剩余）**：C 端「按项目+用户查可选维修申请」，落点见第 5 节 5 步，VO 字段按第 3 节事实 8 修正。...

<!-- MEMORY_FIELDS
{
  "event_name": "contract_conflict_found",
  "goal": "Resolve VO field conflict",
  "summary": "On 2026-12-08, the handoff recorded a contract conflict: frontend mapApplyRow reads maintenanceApplyNo as id, maintenanceName as applyName, sortName as objectType, facilityName as objectName, displayState as status, and applyTime or createTime as applyTime; fetchProjectApplyList reads res?.data or res?.rows, and apply-list.vue builds itemList from row.id and row.applyName, so the new VO must preserve these keys or expose matching keys instead of only using applyNo/applyName/objectType/objectName.",
  "ranges": "41,60-64",
  "source_extraction_id": "632e910d388f4c1baa9abe6513848abd",
  "version": 1,
  "memory_type": "events"
}
-->