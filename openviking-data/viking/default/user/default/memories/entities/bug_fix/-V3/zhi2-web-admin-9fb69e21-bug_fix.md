---
decision_id: -V3/zhi2-web-admin-9fb69e21-bug_fix
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 9fb69e2136434de035e3c5c20ee7d4e3689841a1
created: 2026-12-02
dedup_key: bug_fix:e18d2d65cee05fab
memory_type: bug_fix
---

# fix(entrust-sale): 房屋性质列显式指定 building_property 字典（禅道#7163）



选择楼幢弹窗与委托楼幢列表的「房屋性质」列缺 dictUrl，zs-table-column 按 prop
推导成 building_type/building_nature，命中错误或不存在字典，导致显示原始码值。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->