---
decision_id: --b703b77c-config
source_repo: 苏住房后端
commit_sha: b703b77cb2bb3a34f95ce03f61547097e5c58ed3
created: 2025-12-24
dedup_key: config:501a5029b7913404
memory_type: config
---

# feat(liquibase): 添加 Liquibase 空 Bean 配置



- 创建 LiquibaseEmptyBeanConfig 配置类
- 添加空 Liquibase Bean 的条件配置
- 实现当 Liquibase 未启用时提供占位符 Bean
- 解决 @DependsOn("liquibase") 注解在 Liquibase 禁用时的启动失败问题
- 配置 ConditionalOnMissingBean 条件注解
- 设置空 Bean 返回字符串占位符

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->