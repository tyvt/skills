---
decision_id: estate-manage/data-property-249e4269
source_repo: estate-manage/data-property
commit_sha: 249e42693467536c0db9e103f07467c81d124c46
created: 2026-01-29
dedup_key: df60008b5cdff745
---

# refactor(feeCustomType): 修改费用类型控制器参数类型



- 导入 FeeCustomDto 类
- 将新增方法参数从 FeeCustomType 改为 FeeCustomDto
- 将修改方法参数从 FeeCustomType 改为 FeeCustomDto
- 保持原有业务逻辑不变


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->