---
decision_id: -V3/zhi2-web-admin-c245b393-bug_fix
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: c245b393a2843ebea501b76bc2ae09e5e00179bf
created: 2026-11-02
dedup_key: bug_fix:e5c0269031635646
memory_type: bug_fix
source_issue: 6023
---

# fix(building): 楼幢同步改用 extractBuildingBySurveying 接口(bug6023)



后端备注(禅道 6023, 2026-11-02)通知同步接口更换为 POST /building/building/extractBuildingBySurveying，入参 buildingId、projectId；原 GET /building/syncCoManagement/syncHouseAndObligee 已停用，调用后返回「未查询到有效楼幢信息」。同时补 syncLoading 防重复点击。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->