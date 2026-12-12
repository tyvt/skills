---
decision_id: -V3/zhi2-web-admin-e09210bd-bug_fix
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: e09210bd799fb3afcbb80bbacfd4ab7e2ac7b2b9
created: 2026-10-27
dedup_key: bug_fix:5da51e77f42b928b
memory_type: bug_fix
---

# fix(company): 开业信息报送流程查看携带 companyRecordId 请求审批流



- OperationBtnGroup 在无路由主键时回退 form[primaryKey]
- 入网/开业详情页显式传入 appendixBusId
- 补充流程查看 E2E 断言

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->