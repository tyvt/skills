---
decision_id: -/zhi2-maintenance-07c306df-config
source_repo: 苏住房后端/zhi2-maintenance
commit_sha: 07c306dffb1fc58624045159a3d8fd8175b110f2
created: 2026-02-09
dedup_key: config:5a8a6b8a0d9c2bef
memory_type: config
---

# feat(fundWithdraw): 新增支用申请打印功能并优化业务逻辑



- 移除新增和修改支用申请的权限验证和API文档注解
- 添加PrintConfigDto依赖用于打印配置
- 实现printList方法支持支用申请打印功能
- 在FundWithdrawApplyProjectDto和FundWithdrawApplyTypeDto中添加id字段
- 优化合同支付明细查询逻辑，支持多条记录处理
- 完善支用申请保存逻辑，支持编辑更新模式
- 添加删除校验，确保待提交状态才能删除
- 优化可申请维修项目查询，增加合同关联过滤
- 集成远程打印服务，实现打印模板配置功能

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->