---
decision_id: estate-manage-v3/common-utils-a8b27825-config
source_repo: estate-manage-v3/common-utils
commit_sha: a8b2782500e492c83b7c154288d399b63f535366
created: 2026-03-24
dedup_key: config:f4845f237257eda4
memory_type: config
---

# refactor(config): 添加@Configuration注解并标记TokenService为服务组件



- 在SmsConfig类上添加@Configuration注解以明确配置类身份
- 在TokenService类上添加@Service注解以标识其为Spring管理的服务组件
- 优化Spring上下文组件扫描和依赖管理
- 改善代码的可维护性和规范性

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->