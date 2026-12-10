---
decision_id: estate-manage-v3/common-api-cbe4acf3
source_repo: estate-manage-v3/common-api
commit_sha: cbe4acf3c0661f1fb7ddc55d86d04019c358cf12
created: 2026-03-20
dedup_key: 9ffaad8f2d12dfaf
---

# refactor(api): 为远程服务接口添加@Primary注解



- 移除RemoteCompanyRecordService中@FeignClient的primary属性，改为使用@Primary注解
- 移除RemoteRegionService中@FeignClient的primary属性，改为使用@Primary注解
- 保证在Spring容器中优先注入该Feign客户端实现
- 优化服务调用时的自动装配优先级设置

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->