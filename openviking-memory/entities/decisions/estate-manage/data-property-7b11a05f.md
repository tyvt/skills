---
decision_id: estate-manage/data-property-7b11a05f
source_repo: estate-manage/data-property
commit_sha: 7b11a05fa1402931cdd6c73b65b3ced60fb984c7
created: 2026-02-04
dedup_key: a74a8199d38eb8da
---

# fix(fundWithdraw): 修复资金支用申请中的字段映射和验证问题



- 修改 FundWithdrawApplyProjectDto 中的字段名称：receiverName 改为 disburseName，
  payeeAccount 改为 disburseAccount，openAccountBank 改为 disburseOpenBank
- 在 FeeCustomTypeServiceImpl 中添加实体存在性检查，避免空指针异常
- 添加 BigDecimal 的四舍五入模式以确保金额精度
- 修复资金支用申请中的字段赋值错误，统一使用正确的字段名
- 修复 FundWithdrawScopeServiceImpl 中的金额验证逻辑和查询条件判断
- 添加 PayTypeEnum.DOWN_PAYMENT 类型的资金申请查询条件


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->