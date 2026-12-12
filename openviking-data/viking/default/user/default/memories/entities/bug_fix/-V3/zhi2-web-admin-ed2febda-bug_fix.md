---
decision_id: -V3/zhi2-web-admin-ed2febda-bug_fix
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: ed2febdac9e78db35db122b39792b1781e928d08
created: 2026-11-03
dedup_key: bug_fix:693434797d7ad870
memory_type: bug_fix
source_issue: 6094
---

# fix(agreement): 监管协议选楼幢接口恢复为 buildinginfo/xyBuilding (bug 6094)



后端确认 /building/building/xyBuilding 不存在（6885d79be 误改），恢复为 /building/buildinginfo/xyBuilding。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->