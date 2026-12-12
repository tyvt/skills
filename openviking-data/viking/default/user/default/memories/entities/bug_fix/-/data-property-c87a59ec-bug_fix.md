---
decision_id: -/data-property-c87a59ec-bug_fix
source_repo: 苏住房后端/data-property
commit_sha: c87a59ec6d66399d1ef8501d085716117a5da7cc
created: 2026-04-03
dedup_key: bug_fix:8d54ae5011a9c65f
memory_type: bug_fix
source_issue: 43309
---

# 43309 【物管-V2.6.X】合同/报价单详情，付款比例那已支付的“通知书编号”未显示 http://zentao.zhi.com/bug-view-43309.html



fix(fundWithdraw): 解决补录记账记录重复生成通知书问题

- 添加补录记账记录不能生成通知书的校验逻辑
- 优化通知书编号生成，避免多次调用
- 更新支用申请的通知书编号和生效日期
- 同步更新合同支付明细中的通知书编号
- 保证数据一致性和业务规则正确性

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->