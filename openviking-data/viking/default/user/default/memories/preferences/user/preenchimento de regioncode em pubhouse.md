---
audit_status: valid
last_checked: 2026-11-29T20:23:13+08:00
verdict_note: pubHouse/index.vue、detail.vue 中 regionCode 与 project.region 均命中，描述与代码一致。
---
- 当提交 `/benefit/pubHouse` 时，缺少 `regionCode`，且 `subdistrict`/`community` 被转换成了名称；后端需要代码。
- 在 `index.vue` 和 `detail.vue` 中添加了 `regionCode`；选择物业管理区域时直接赋予代码。
- 在 B 端（B-end），默认使用 `project.region` 填充 `regionCode`。
- 文件：benefit/pubHouse/index.vue, benefit/pubHouse/components/pubHouseDialog.vue, benefit/pubHouse/detail.vue, benefit/pubVenue/detail.vue, benefit/pubParkingSpace/detail.vue
- 源会话：b86fe772-d48c-4f14-83ed-0fae40ff6861 (extracted source=cursor)

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->