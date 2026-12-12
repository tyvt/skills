---
decision_id: estate-manage/zhi2-property-d43e4774-bug_fix
source_repo: estate-manage/zhi2-property
commit_sha: d43e47748fbefe017c268254044a59418cfeba2e
created: 2026-06-05
dedup_key: bug_fix:afefdfa77a142e82
memory_type: bug_fix
---

# feat(knowledgeBase): 添加一级分类列表获取功能



- 新增 topLevel 接口用于获取一级分类列表
- 实现 getTopLevelCategories 业务方法
- 在 KnowledgeBaseCategoryService 中定义接口
- 修复 mapper.xml 中的字段映射错误
- 添加相应的 API 文档注解
- 配置分页查询逻辑以支持分类展示需求

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->