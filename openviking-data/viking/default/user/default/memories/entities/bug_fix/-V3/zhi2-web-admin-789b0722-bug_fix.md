---
decision_id: -V3/zhi2-web-admin-789b0722-bug_fix
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 789b0722b4dd4bda07dc7e58512b5fd801166dce
created: 2026-11-09
dedup_key: bug_fix:2da5ef70057ce2ad
memory_type: bug_fix
source_issue: 6372
---

# test(e2e): 开发企业变更审核后详情页无提交/编辑按钮 回归用例（禅道#6372）



- bug6372-direct-detail.spec.js：直连已备案变更单详情，断言无提交/编辑按钮
- company-record-change-after-approval.spec.js：管理端列表选 bizState=2 变更单进详情断言
--story=6372

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->