---
decision_id: -V3/zhi2-web-admin-72561b36
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 72561b36ad341c5bbff358e382b973d2ca1b62cb
created: 2026-11-11
dedup_key: 1caa3ec7411bb6bd
---

# fix(agency-personnel): 变更详情字段角标改用归一化比对，修复发起变更即多处显示变更标识



brokerage institution - practitioner change: changeBadge 原用原始 !== 比对当前值与快照值，与兄弟变更页(经纪分支/租赁人员/企业人员)不一致，导致未修改即误显变更标识。改为委托 changeObjectMixins.changeBadgeValue（日期 yyyy-MM-dd 归一化、空值统一、String 归一），行为与其余变更详情页一致。

Refs: 禅道 bug 6464

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->