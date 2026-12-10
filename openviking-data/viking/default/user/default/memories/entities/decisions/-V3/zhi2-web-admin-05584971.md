---
decision_id: -V3/zhi2-web-admin-05584971
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 05584971e66a94367b97c3b744a6b25b3050817e
created: 2026-11-06
dedup_key: c12c1e32bddd7af2
---

# fix(bug6164): 监管账户开户选择网点按所选承办银行名称过滤



承办银行的 bankNum 是各网点自身码，并非联行表大行代码，当 bankCode 做 eq 匹配永远命中不了，导致返回全部网点。
改为按承办银行名称(bankName)匹配联行表 bank_name 过滤，覆盖该行全部网点；移除误用的 bankCode。
- BranchOneDialog: 非树模式仅以 bankName 过滤，不再传 bankCode
- mainAccount/regulatoryAccountNew detail: 选择开户网点去掉 bankCode 传参

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->