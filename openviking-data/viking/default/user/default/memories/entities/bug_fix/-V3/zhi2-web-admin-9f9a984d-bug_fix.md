---
decision_id: -V3/zhi2-web-admin-9f9a984d-bug_fix
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 9f9a984d1012b0e02713d963afc2884be259f21a
created: 2026-11-04
dedup_key: bug_fix:a474a5b53c883007
memory_type: bug_fix
source_issue: 6179
---

# fix(presale): 现售备案申请详情页下线电子签按钮 (bug 6179)



产品确认现售备案不再需要电子签，隐藏详情页「电子签」按钮，
并去掉提交按钮对 signState 的门控（bizState=0 即可提交），
移除不再使用的 showSignButton / signBtnTestId / handleSign。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->