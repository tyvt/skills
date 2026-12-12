---
decision_id: -V3/zhi2-web-admin-617fa843-bug_fix
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 617fa843b1dbcf3335045409928c7dc00521aa68
created: 2026-11-11
dedup_key: bug_fix:81e70267fc0d5280
memory_type: bug_fix
source_issue: 6365,6464
---

# fix(company-record): 补导出 LEASE_CHANGE_FLOW_BUS_CODE，修复租赁机构变更详情构建报错



AgencyBasicInfoDetail.vue 在 bug 6365 引入租赁机构分支时引用了 LEASE_CHANGE_FLOW_BUS_CODE，但 companyRecord.js 未导出该常量，导致 rolldown 构建报 MISSING_EXPORT 中断。按 companyRecordFlowTarget.js 约定的三元组（开发 qybgxq / 经纪 jjjgbgxq / 租赁 zljgbgxq）补导出，与租赁变更要件码 zljgbgxq 一致。

Refs: 禅道 bug 6464（构建阻断修复）

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->