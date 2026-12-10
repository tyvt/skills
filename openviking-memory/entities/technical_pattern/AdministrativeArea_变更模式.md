# AdministrativeArea 变更模式
Suzhou Real Estate Monitoring V3 已完成机构记录变更列表页和详情页的 administrativeArea 字段转换。
## 变更
- companyRecord.js 增加了针对 pageCompanyRecordChanges、getCompanyRecordChangeDetail 和 updateCompanyRecordChange 的 JSDoc，并新增了 addCompanyRecordChange API wrapper。
- change/index.vue 将查询参数从 regionCode 改为 administrativeArea。
- change/index.vue 将表格列改为使用 dict-url="ECONOMIC_INSTITUTIONS_REGION"，并删除了 formatRegion 方法。
- change/detail.vue 和 toB/companyRecord/detail.vue 也同步进行了调整。
## 文件
- zhi2-web-admin/src/api/company/companyRecord.js
- zhi2-web-admin/src/views/company/companyRecordAgency/change/index.vue
- zhi2-web-admin/src/views/company/companyRecordAgency/change/detail.vue
- zhi2-web-admin/src/views/toB/companyRecord/detail.vue
## 验证与来源
- 验证证据：提取来源 source=cursor project=Suzhou Real Estate Monitoring V3。
- 项目：Suzhou Real Estate Monitoring V3；来源 session ID：81bf5be6-c0ce-46ce-b29f-c26f9c1c7127。
- 代码基线：none。

<!-- MEMORY_FIELDS
{
  "category": "technical_pattern",
  "name": "record_change_admin",
  "source_extraction_id": "e89af3197010451c82e4f951e0c5fd15",
  "version": 2,
  "memory_type": "entities"
}
-->