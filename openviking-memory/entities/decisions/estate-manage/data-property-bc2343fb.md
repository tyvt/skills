---
decision_id: estate-manage/data-property-bc2343fb
source_repo: estate-manage/data-property
commit_sha: bc2343fb591b4266e6c8daa9288baf8f8dd4cb1b
created: 2026-02-05
dedup_key: 768a9f7c9d1e7e68
---

# feat(fund-withdraw): 添加费用类型字段并优化支取申请逻辑



- 在ContractPayDetailListDto中新增费用类型和费用类型名称字段
- 重构FundWithdrawApplyMapper.xml中的查询语句，优化JOIN条件和字段映射
- 修改MainProjectPayListVo中金额字段名称从currentAppliPay改为applyAmount
- 添加合同支付明细序号为空时的自动处理逻辑
- 完善支取申请时的验证机制和异常处理


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->