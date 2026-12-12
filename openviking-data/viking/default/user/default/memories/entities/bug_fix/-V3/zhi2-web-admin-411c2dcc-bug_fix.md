---
decision_id: -V3/zhi2-web-admin-411c2dcc-bug_fix
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 411c2dcc5ee5bedc11ea0bdc382fa5572607ece9
created: 2026-10-30
dedup_key: bug_fix:092569dae2d66aa1
memory_type: bug_fix
---

# fix(register): 切换管理员类型为受托人时不再带出法人信息 (#5946)



- CompanyRegisterSingleForm/InstitutionRegisterSingleForm 的 onAdminTypeChange 切到受托人时清空管理员字段

- 补充 e2e 断言：切受托人后管理员姓名/证件号码/联系电话应为空

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->