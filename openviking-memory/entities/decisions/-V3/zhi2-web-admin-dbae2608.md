---
decision_id: -V3/zhi2-web-admin-dbae2608
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: dbae26082ebbea932e96aa59171b9a7275d70ab7
created: 2026-11-03
dedup_key: 1c073f604fa5cc7f
---

# fix(buildinginfo): 楼幢维护同步改用 extractBuildingBySurveying(bug6023)



禅道 6023 截图对应页面为 projectManagement/buildinginfo/detail.vue（菜单「楼幢维护」、按钮「同步」+刷新图标），上一轮误改到 building/building/detail.vue。本页原调用 POST /building/building/extractBuilding 仅传 buildingId，按后端备注改为 extractBuildingBySurveying 并补 projectId。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->