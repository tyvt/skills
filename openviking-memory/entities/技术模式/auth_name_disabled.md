---
audit_status: valid
last_checked: 2026-11-28T07:48:47+08:00
verdict_note: companyRecordAuth(65)命中真实代码，苏住房G企业授权编辑态禁用企业名称文件存在，描述与代码一致。
---
# 企业授权编辑态禁用企业名称
苏住房G项目企业授权详情页在编辑模式禁用企业名称，新增模式正常选择，统一字段行为。
## 改动要点
- company/userManagement/companyRecordAuth/detail.vue：编辑模式禁用企业名称，新增模式正常选择企业。
## 验证与归属
- 所属项目：苏住房G；来源：苏住房G/048.md。
- 背景：编辑模式企业名称未禁用致字段行为不一致。

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "auth_name_disabled",
  "source_extraction_id": "648ee6c78c33403d80340cd311a1737b",
  "version": 1,
  "memory_type": "entities"
}
-->