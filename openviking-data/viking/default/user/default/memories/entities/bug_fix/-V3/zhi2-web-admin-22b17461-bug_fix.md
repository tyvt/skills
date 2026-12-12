---
decision_id: -V3/zhi2-web-admin-22b17461-bug_fix
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 22b174619e9b2db2b8ea43eb29aea9e1cd608167
created: 2026-11-04
dedup_key: bug_fix:e2997fed9085bedf
memory_type: bug_fix
source_issue: 6164
---

# fix(bug6164): 监管账户开户选择网点按所选承办银行过滤，修复弹窗高度



- BranchOneDialog: 非树模式支持 bankName/bankCode 作为网点过滤条件
- unionBankBranch: 透传 bankName/bankCode
- mainAccount/detail: 选择网点传 bankName/bankCode 并按 tableScroll 修正弹窗高度
- regulatoryAccountNew/detail: 选择网点传 bankName/bankCode 过滤

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->