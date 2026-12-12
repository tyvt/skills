---
decision_id: -/zhi2-property-b6fbfa7c-deploy_env
source_repo: 苏住房后端/zhi2-property
commit_sha: b6fbfa7c7102c224ea30da1ecf05b650f9c9d058
created: 2026-10-28
dedup_key: deploy_env:ffa7848f99414a4c
memory_type: deploy_env
source_issue: 5801
---

# bug 5801 【苏住房生产环境】公共查询-物业管理信息月报表，10月历史累计的计算需要做特殊处理



2026-10 月报的历史累计递推基值改取「9 月历史累计 + 9 月本月新增」（生产上 9 月历史累计未含 9 月新增），详情/保存/导入本月三处口径统一，其余月份不变。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->