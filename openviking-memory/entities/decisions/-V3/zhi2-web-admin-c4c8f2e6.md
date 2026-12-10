---
decision_id: -V3/zhi2-web-admin-c4c8f2e6
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: c4c8f2e6b0c7fdb4f6d977942374f31ab1c6ffff
created: 2026-11-09
dedup_key: 62a70e720168129a
---

# fix: 开发企业变更审核后不显示提交/编辑按钮（禅道#6372）



开发企业变更详情页原用 agency 的 displayStatus 判定提交/编辑按钮显隐，但开发企业变更以 bizState 为准、displayStatus 缺失，导致主管部门审核后(bizState='2')仍显示按钮。
改为基于开发企业变更权威状态 changeBizState 判断，仅在待提交('0')时显示提交/编辑按钮。

--story=6372

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->