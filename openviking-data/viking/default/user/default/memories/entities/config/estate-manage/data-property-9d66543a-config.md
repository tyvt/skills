---
decision_id: estate-manage/data-property-9d66543a-config
source_repo: estate-manage/data-property
commit_sha: 9d66543addf1f8e838562e702e462e6704a92349
created: 2026-02-03
dedup_key: config:4be71152ea392ab6
memory_type: config
---

# feat(allocation): 添加支用申请事务传播配置



- 引入 Spring 事务注解支持
- 为 drawApply 方法配置 MANDATORY 事务传播行为
- 确保支用申请操作在现有事务上下文中执行

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->