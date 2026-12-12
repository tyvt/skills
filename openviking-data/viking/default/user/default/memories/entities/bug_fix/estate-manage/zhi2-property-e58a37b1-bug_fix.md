---
decision_id: estate-manage/zhi2-property-e58a37b1-bug_fix
source_repo: estate-manage/zhi2-property
commit_sha: e58a37b19ee69ce942b91be38a664c44cfa9a4d8
created: 2026-06-10
dedup_key: bug_fix:035d4d4b50a58ffa
memory_type: bug_fix
---

# fix(workorder): 修复工单分类查询排序逻辑



- 在 WorkOrderCategoryMapper.xml 中添加 category_type 排序字段
- 在 WorkOrderCategoryServiceImpl 中补充分类类型和创建时间排序逻辑
- 确保查询结果按分类类型、排序顺序和创建时间降序排列

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->