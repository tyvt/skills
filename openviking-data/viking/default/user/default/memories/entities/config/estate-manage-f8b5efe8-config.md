---
decision_id: estate-manage-f8b5efe8-config
source_repo: estate-manage
commit_sha: f8b5efe80d50ce6facf40ff4b68f649e715e3b9e
created: 2025-12-30
dedup_key: config:11e0bbd36c4a126e
memory_type: config
---

# refactor(liquibase): 优化Liquibase空Bean配置



- 添加SpringLiquibase依赖注入
- 添加ConditionalOnProperty注解支持配置控制
- 修改空Bean实现方式，使用SpringLiquibase设置shouldRun为false
- 移除字符串占位符方式，采用更规范的Bean配置方式

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->