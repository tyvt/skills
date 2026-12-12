---
decision_id: estate-manage/zhi2-maintenance-47df173e-config
source_repo: estate-manage/zhi2-maintenance
commit_sha: 47df173e1c13e8a80bcaa32f911fa3994e246629
created: 2026-04-15
dedup_key: config:8c708b063282f8c7
memory_type: config
---

# test(fundWithdraw): 添加资金提取申请服务的单元测试



- 创建了 FundWithdrawApplyServiceImpl 的完整测试类
- 实现了维修费进度款项目的可见性过滤测试
- 添加了其他费用类型项目申请逻辑的测试用例
- 验证了预览和正式申请时支付明细的选择逻辑
- 测试了不同费用类型下项目显示和隐藏的业务规则
- 确保历史申请不影响当前可申请状态的判断逻辑
- 集成了 MyBatis Plus 表信息初始化配置
- 使用 Mockito 模拟了所有依赖服务和数据访问层

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->