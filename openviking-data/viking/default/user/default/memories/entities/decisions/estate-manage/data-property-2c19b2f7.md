---
decision_id: estate-manage/data-property-2c19b2f7
source_repo: estate-manage/data-property
commit_sha: 2c19b2f788f4424be4b0f98e0e8b93f397c665f8
created: 2026-01-26
dedup_key: c3c8a549f4676236
---

# feat(fundWithdraw): 实现维修资金支用申请功能



- 添加合同编号查询方法 getByNo
- 新增付款序号字段 paymentSerial 到 ContractPayDetail 和 ContractPayDetailDto
- 将 ContractPayDetailDto 中的 paymentProportion 类型从 Long 改为 BigDecimal
- 在 FundWithdrawApplyMapper 中新增查询待申请列表相关方法
- 实现支用申请服务类中的待申请列表、费用类型合同、付款明细等业务逻辑
- 添加从维修项目生成支用申请的核心业务流程
- 优化 AllocationServiceImpl 中的字符串判空逻辑
- 修复 MaintenanceFeeDtl 中的字段映射错误
- 创建 FundWithdrawApplyProjectDto 数据传输对象
- 实现支用申请编码生成功能

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->