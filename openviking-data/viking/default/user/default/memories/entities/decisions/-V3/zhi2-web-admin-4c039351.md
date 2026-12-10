---
decision_id: -V3/zhi2-web-admin-4c039351
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 4c0393519f66021aaed78435ce3bf28a37905a6b
created: 2026-10-23
dedup_key: 6937505dc7aee6d3
---

# fix(分支机构): 业务状态改用 biz_state 字典与筛选传参



列表原使用 branch_record_state，导致 bizState=1 显示为已备案且筛选已备案传 1。改为 biz_state 展示与查询；已注销筛选项映射 cancelStatus=1。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->