---
decision_id: -/data-property-83db3aba-config
source_repo: 苏住房后端/data-property
commit_sha: 83db3abadf080b83d69243a9f5a25632320dc03a
created: 2026-02-10
dedup_key: config:68467fdb36e3714f
memory_type: config
---

# feat(fundWithdraw): 添加资金提取申请打印功能



- 在FundWithdrawApplyController中新增print接口用于打印通知书
- 在FundWithdrawApplyService中定义print方法并实现相关逻辑
- 实现资金提取申请完成状态下的打印列表过滤功能
- 添加打印次数统计和最后打印时间记录
- 更新资金提取申请实体的打印状态和计数字段
- 在PrintInfoDTO中增加printApi字段支持打印配置

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->