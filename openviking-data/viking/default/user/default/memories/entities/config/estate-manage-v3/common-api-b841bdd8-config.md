---
decision_id: estate-manage-v3/common-api-b841bdd8-config
source_repo: estate-manage-v3/common-api
commit_sha: b841bdd86b39e23b067d855aed58200b883bcf7b
created: 2026-03-24
dedup_key: config:86822a4d175f28e8
memory_type: config
---

# refactor(feign): 统一和调整FeignClient的contextId和服务常量



- 调整FeignClientConstants中房屋服务的contextId和path，明确区分building和property模块
- 统一外部微信和支付宝支付服务的contextId命名，避免重复
- 为所有Feign客户端接口添加唯一的contextId，提升服务识别度
- 注释并屏蔽FeignServiceConstants中所有模块服务的常量，防止直接使用
- 在pom.xml中引入Spring Cloud依赖管理和内部模块版本属性，完善依赖管理
- 优化FeignClient注解中的value和contextId配置，保证服务调用精确匹配

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->