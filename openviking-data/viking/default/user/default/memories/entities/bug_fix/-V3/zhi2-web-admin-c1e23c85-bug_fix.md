---
decision_id: -V3/zhi2-web-admin-c1e23c85-bug_fix
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: c1e23c8598ec49350ef1c80b31f42b62925647af
created: 2026-10-29
dedup_key: bug_fix:a0590eeaa2bd10e3
memory_type: bug_fix
---

# fix(projectRecord): 宗地/证书增删入口改按备案状态判定



- ParcelTable/ProjectCertificateTabs 统一以 editable(bizState=0 或空) 判定可操作性

- 已备案(2)、审核中(1) 隐藏新增/删除/勾选列/行内编辑，仅保留查看

- 未备案时不再受 formMode 影响，查看态同样可维护

- 移除 ParcelTable 的 readonly prop 及 detail/changeDetail 两处传参

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->