---
decision_id: estate-manage-cc5ab1d1-bug_fix
source_repo: estate-manage
commit_sha: cc5ab1d1dc8af6c43160bad522ecd0480efe121a
created: 2025-12-31
dedup_key: bug_fix:901acbb539087a0a
memory_type: bug_fix
---

# fix(config): 修复Liquibase配置属性名称



- 将条件注解中的属性名从 liquibase.enabled 更新为 spring.liquibase.enabled
- 确保配置在Liquibase未启用时正确生效

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->