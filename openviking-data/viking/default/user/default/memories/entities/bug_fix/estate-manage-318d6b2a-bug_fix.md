---
decision_id: estate-manage-318d6b2a-bug_fix
source_repo: estate-manage
commit_sha: 318d6b2af2f3da5829d0a18527557ddf1da72eed
created: 2025-12-30
dedup_key: bug_fix:a7ebbc116c1c02db
memory_type: bug_fix
---

# fix(config): 修复 Liquibase 条件配置问题



- 移除 matchIfMissing = true 配置，确保仅在 liquibase.enabled=false 时生效
- 修正空 Bean 配置的条件判断逻辑

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->