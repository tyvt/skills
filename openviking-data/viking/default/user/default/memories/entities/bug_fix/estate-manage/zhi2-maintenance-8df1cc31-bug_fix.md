---
decision_id: estate-manage/zhi2-maintenance-8df1cc31-bug_fix
source_repo: estate-manage/zhi2-maintenance
commit_sha: 8df1cc315fc38662da6c7cd489b9ad1b97ed08b7
created: 2026-03-02
dedup_key: bug_fix:8d4aae764980872a
memory_type: bug_fix
---

# fix(feeCustomType): 更新合同决算金额



- 在费用自定义类型服务中添加合同决算金额更新逻辑
- 当业务类型为决算时，将金额J设置为合同总费用决算字段
- 使用LambdaUpdateWrapper根据费用自定义类型ID更新合同护卫记录
- 确保决算金额与对应合同的关联关系正确更新

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->