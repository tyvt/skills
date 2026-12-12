---
decision_id: estate-manage/zhi2-external-2b64ef13-config
source_repo: estate-manage/zhi2-external
commit_sha: 2b64ef13b48d312b15c2b85ff37d1eeac11df526
created: 2026-03-05
dedup_key: config:887aee2f69884db7
memory_type: config
---

# feat(dependencies): 添加Redisson依赖配置



- 在zhi2-be-parent中添加redisson-spring-boot-starter依赖
- 将zhi2-common-redis中的redisson依赖替换为spring-boot-starter版本
- 在zhi2-commons中添加redisson版本管理和相关依赖
- 从zhi2-external中移除重复的redisson版本定义

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->