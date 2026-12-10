---
decision_id: estate-manage-v3/data-property-2dbd86ae
source_repo: estate-manage-v3/data-property
commit_sha: 2dbd86ae7061f253ec1cd7b2f2ae89c5b758abae
created: 2026-03-20
dedup_key: d47fd9282d5054f5
---

# refactor(api): 统一数据库映射XML中resultType的包路径



- 将BuildingChangeMapper.xml中的resultType由com.zhishu.building更正为com.zhishu.dataProperty.building
- 修正BuildingMapper.xml中所有resultType包路径由serverApi修改为commonApi
- 更新CompanyRecordMapper.xml中resultType包路径由serverApi到commonApi的修改
- 修改NotificationPublicityMapper.xml中resultType包路径一致性调整
- 包含对FacilityController、FacilityServiceImpl和StandardItemService的相关变更适配

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->