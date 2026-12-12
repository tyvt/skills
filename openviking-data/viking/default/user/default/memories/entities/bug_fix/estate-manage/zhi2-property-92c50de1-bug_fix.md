---
decision_id: estate-manage/zhi2-property-92c50de1-bug_fix
source_repo: estate-manage/zhi2-property
commit_sha: 92c50de183a28b5019f89b9c72a3006bf721ca75
created: 2026-06-08
dedup_key: bug_fix:378e551eab58c374
memory_type: bug_fix
---

# fix(knowledgeBase): 修复知识库关键字验证逻辑



- 将关键字数量限制从10个调整为5个
- 添加新增知识库时的关键字校验
- 添加更新知识库时的关键字校验
- 实现关键字长度验证（单个关键字不超过10字符）
- 实现关键字内容验证（仅允许中英文数字）

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->