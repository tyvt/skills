---
decision_id: -V3--628e537a-bug_fix
source_repo: 苏州市房地产检测V3后端仓库
commit_sha: 628e537a683f9f3f9abe1613b5fa470204332d15
created: 2026-11-06
dedup_key: bug_fix:6814c950fc5c88a5
memory_type: bug_fix
source_issue: 6164
---

# fix(bug6164): 联行网点查询支持按承办银行(workBankId)反查名称过滤



前端只传承办银行ID时，后端反查承办银行名称作为 bankName 过滤，避免返回全部网点。
- SysUnionBankQueryDto 新增 workBankId
- SysUnionBankServiceImpl.page 当仅带 workBankId 时反查 bankName 过滤
- RemoteBankBranchService 新增 getBankNameByBankId（含降级）
- BankBranchApiImpl 实现按 workBankId 查询承办银行名称

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->