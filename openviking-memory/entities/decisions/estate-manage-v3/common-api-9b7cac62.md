---
decision_id: estate-manage-v3/common-api-9b7cac62
source_repo: estate-manage-v3/common-api
commit_sha: 9b7cac62338ba64d9d4d291a05540d29b1acf93d
created: 2026-03-31
dedup_key: 8b30e7b622de6a20
---

# fix(facility): 修改维保设施服务FeignClient路径



- 将FeignClient常量中维保设施服务的路径从/maintenance/facility修改为/dataProperty/facility
- 更新RemoteFacilityService接口上的FeignClient注解路径对应调整
- 保证路径与服务端接口保持一致，修正调用错误风险


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->