---
audit_status: valid
last_checked: 2026-11-29T00:43:57+08:00
verdict_note: pubHouse/index.vue含regionCode、form.regionCode=project.region，subdistrict/community保留代码不转名称，符合描述
---
- 当提交 `/benefit/pubHouse` 时，添加 `regionCode` 并在选择物业管理区域时直接分配代码；B端默认将 `project.region` 填入 `regionCode`。
- 避免将 `subdistrict` 和 `community` 转换为名称，因为后端需要代码。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->