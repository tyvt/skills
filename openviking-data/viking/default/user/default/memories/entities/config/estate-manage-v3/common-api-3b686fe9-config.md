---
decision_id: estate-manage-v3/common-api-3b686fe9-config
source_repo: estate-manage-v3/common-api
commit_sha: 3b686fe9ecdb73a3a66d6a32adf7621cded73abb
created: 2026-03-23
dedup_key: config:18804a74d227ff9c
memory_type: config
---

# refactor(common): 统一Feign Client服务名称常量及引用



- 新增FeignServiceConstants类，集中管理所有微服务feign-service名称配置
- 新增FeignClientConstants类，集中管理所有Feign Client的contextId与path配置
- 将各模块Feign Client引用的服务名称替换为FeignServiceConstants中对应常量，避免硬编码
- 优化Feign Client注解中的value属性，使用常量统一配置，方便后续维护和调整
- 调整相关import，统一导入FeignServiceConstants
- 保持模块划分清晰，代码结构更规范，提升可维护性和一致性

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->