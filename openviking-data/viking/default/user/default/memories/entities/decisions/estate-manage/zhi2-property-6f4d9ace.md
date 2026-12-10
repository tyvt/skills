---
decision_id: estate-manage/zhi2-property-6f4d9ace
source_repo: estate-manage/zhi2-property
commit_sha: 6f4d9ace954b5564bcdf8394fe3489f94425f30a
created: 2026-06-15
dedup_key: a592310d91af28fb
---

# fix(knowledgeBase): 修复知识库分类搜索功能



- 移除数据库层面的名称模糊搜索，改为在内存中进行完整分类树查询
- 优化搜索逻辑，确保祖先节点完整性可追溯
- 在内存中实现名称模糊匹配，提升搜索准确性
- 重构匹配节点筛选逻辑，修复分类ID收集机制

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->