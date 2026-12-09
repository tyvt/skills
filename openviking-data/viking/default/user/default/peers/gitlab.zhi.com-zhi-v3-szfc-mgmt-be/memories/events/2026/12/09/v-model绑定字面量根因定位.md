# Summary
交接记录显示，7 处 `v-model="form.xxx"` 被写在 `<input ...>` 闭合标签之后并作为文本节点渲染，导致字面量外露；精确位置为 `stepHouseInfo.vue:91`（`v-model="form.coOwners[0].name"`）、`:95`（`v-model="form.coOwners[0].idNo"`）、`stepLeaser.vue:75`（`form.signDate`）、`:81`（`form.startDate`）、`:104`（`form.rent`）、`:130`（`form.area`）、`:134`（`form.remark`）。
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: ...32 |     - **根因精确锁定**：7 处 `v-model="form.xxx"` 被写在 `<input ...>` 闭合标签**之后**当文本节点渲染，导致字面量外露。精确行号：`stepHouseInfo.vue:91`（`v-model="form.coOwners[0].name"`）、`:95`（`v-model="form.coOwners[0].idNo"`）；`stepLeaser.vue:75`（`form.signDate`）、`:81`（`form.startDate`）、`:104`（`form.rent`）、`:130`（`form.area`）、`:134`（`form.remark`）。修法：把 ` v-model="form.xxx"` 从 `>` 之后移入 `<input ...>` 标签内（紧邻 `>` 之前）。
33 |
34 | ## 未完成
35 | 按优先级：
36 | 1. **【P0】修 7 处 v-model 字面量外露 + 重建验证门**：按第 6 节行号把 `v-model` 移入 input 标签内 → `build:h5`（EXIT=0）→ `set viewport 390 844` + `?...

<!-- MEMORY_FIELDS
{
  "event_name": "v-model绑定字面量根因定位",
  "goal": "定位外露根因",
  "summary": "交接记录显示，7 处 `v-model=\"form.xxx\"` 被写在 `<input ...>` 闭合标签之后并作为文本节点渲染，导致字面量外露；精确位置为 `stepHouseInfo.vue:91`（`v-model=\"form.coOwners[0].name\"`）、`:95`（`v-model=\"form.coOwners[0].idNo\"`）、`stepLeaser.vue:75`（`form.signDate`）、`:81`（`form.startDate`）、`:104`（`form.rent`）、`:130`（`form.area`）、`:134`（`form.remark`）。",
  "ranges": "4-7",
  "source_extraction_id": "2adfe846840c475382fe86b9051c8f9e",
  "version": 1,
  "memory_type": "events"
}
-->