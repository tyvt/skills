---
decision_id: --a6410f2a-bug_fix
source_repo: 苏住房后端
commit_sha: a6410f2ae914861e9e077a3b19ae408bb0648b5e
created: 2026-01-30
dedup_key: bug_fix:cd6ed2d41223cb19
memory_type: bug_fix
---

# feat(feeCustomType): 添加公司记录名称字段并完善数据映射



- 在 FeeCustomDto 中新增 companyRecordName 字段
- 完善费用自定义类型服务中的数据映射逻辑
- 为预算和最终结算业务类型添加公司记录ID和名称的赋值
- 修复最终结算业务类型中的金额字段重复赋值问题

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->