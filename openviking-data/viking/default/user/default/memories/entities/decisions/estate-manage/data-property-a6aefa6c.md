---
decision_id: estate-manage/data-property-a6aefa6c
source_repo: estate-manage/data-property
commit_sha: a6aefa6c4bf98b76a8ae934fff3435d6b9c4022e
created: 2026-01-31
dedup_key: 4f98bb1feb0c5f3b
---

# fix(fundWithdraw): 修复资金支用申请中的验证和逻辑问题



- 将contractPayDetailId字段验证从@NotBlank改为@NotNull
- 修复质保金支付类型检查逻辑，移除对guaranteeEnd为空的判断条件
- 优化前序合同付款明细检查逻辑，修正错误提示信息
- 更新合同支付明细序号检查范围，支持多笔后续明细
- 添加累计支付比例超100%的验证检查
- 添加申请金额异常负数检查
- 添加专户可用金额不足验证
- 在申请成功后更新合同支付明细的支用申请编码


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->