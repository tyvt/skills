---
decision_id: estate-manage-v3/common-api-98060670
source_repo: estate-manage-v3/common-api
commit_sha: 98060670657b2ab19f6702755855b4579fecb282
created: 2026-03-24
dedup_key: baeca260a2c40835
---

# fix(RemoteFacilityService): 修正FeignClient注解的value属性



- 将FeignClient注解中的value属性从SERVICE_MAINTENANCE改为DATA_PROPERTY
- 保持path、contextId及fallbackFactory配置不变
- 修正服务调用绑定，确保正确指向数据属性服务

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->