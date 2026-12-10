---
decision_id: estate-manage/data-property-c3b3a183
source_repo: estate-manage/data-property
commit_sha: c3b3a183778f0d1dfeb2e4cd655a2a78a114089c
created: 2026-02-03
dedup_key: eef29f4183996eb2
---

# fix(account): 修复账户冻结服务中的金额计算错误



- 修正了账户余额比较时使用的变量，从drawAmount改为specialAmount
- 在账户余额更新逻辑中添加注释说明只能扣减专户金额
- 确保账户余额扣减操作使用正确的专户金额变量


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->