---
decision_id: estate-manage-v3/data-property-136cb8fd
source_repo: estate-manage-v3/data-property
commit_sha: 136cb8fdc37700060741bf562eda656662296a76
created: 2026-03-31
dedup_key: 226a2694d7674b23
---

# refactor(api): 优化公共设施相关接口路径



- 将FacilityController的请求路径由/maintenance/facility修改为/dataProperty/facility
- 将FacilityDefinitionController的请求路径由/maintenance/facilityDefinition修改为/dataProperty/facilityDefinition
- 将FacilityFieldDefinitionController的请求路径由/maintenance/facilityFieldDefinition修改为/dataProperty/facilityFieldDefinition
- 将FacilityFundAllotRangeController的请求路径由/maintenance/facilityFundAllotRange修改为/dataProperty/facilityFundAllotRange
- 将StandardItemController的请求路径由/maintenance/standardItem修改为/dataProperty/standardItem
- 将StandardItemTypeController的请求路径由/maintenance/standardItemType修改为/dataProperty/standardItemType

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->