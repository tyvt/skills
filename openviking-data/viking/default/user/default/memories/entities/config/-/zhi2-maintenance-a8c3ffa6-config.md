---
decision_id: -/zhi2-maintenance-a8c3ffa6-config
source_repo: 苏住房后端/zhi2-maintenance
commit_sha: a8c3ffa6553a5fcd84c49d061bf0963f39944b27
created: 2026-02-10
dedup_key: config:e0caf13ad6116412
memory_type: config
---

# refactor(fundWithdraw): 优化资金支用申请服务实现



- 移除提交和审批方法的全局事务注解
- 添加完成方法并实现全局事务管理
- 集成系统参数配置服务用于通知书区域编码和有效期配置
- 实现通知书号码自动生成逻辑
- 添加合同支付明细验证检查
- 更新空值判断条件语句格式
- 移除银行外部服务依赖注入
- 添加通知书生效日期和打印状态字段设置

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->