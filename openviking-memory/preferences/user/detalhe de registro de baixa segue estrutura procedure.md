---
audit_status: valid
last_checked: 2026-11-29T17:27:33+08:00
verdict_note: scrappedRecord/detail.vue 含 detailMixins、HeadTitle、headTitleList，与详情页实现方式一致
---
- 在 `scrappedRecord/detail.vue` 中使用 `detailMixins`+`HeadTitle`+`DetailTemplate` 实现报废记录详情页面。
- 将 `detailApiFull` 配置为 `GET /dataProperty/scrappedRecord/{id}`；表单项与 `ScrappedRecordDto` 及设计稿对齐。
- 验证证据: cursor session=9d46bdf7-9e8f-42c5-85bc-23a99ef581f6; 涉及文件: d:/repository/产品2.0/zhi2-web-admin/src/views/dataProperty/scrappedRecord/detail.vue, d:/repository/产品2.0/zhi2-web-admin/src/views/dataProperty/scrappedRecord/index.vue, d:/repository/产品2.0/zhi2-web-admin/src/mixins/detailMixins.js, d:/repository/产品2.0/zhi2-web-admin/src/mixins/form.js

## 验证与归属
- 所属项目：产品2.0
- 验证证据：extracted source=cursor project=产品2.0
- 来源会话：9d46bdf7-9e8f-42c5-85bc-23a99ef581f6


<!-- MEMORY_FIELDS
{
  "user": "user",
  "topic": "Detalhe de registro de baixa segue estrutura procedure",
  "source_extraction_id": "1c24d55cf1d3406f8b4fcfae3956c253",
  "version": 1,
  "memory_type": "preferences"
}
-->


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->