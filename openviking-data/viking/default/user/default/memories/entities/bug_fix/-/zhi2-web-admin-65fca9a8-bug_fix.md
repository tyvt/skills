---
decision_id: -/zhi2-web-admin-65fca9a8-bug_fix
source_repo: 园区公共收益/zhi2-web-admin
commit_sha: 65fca9a8b25400e79a9afded6625f220b3183e95
created: 2026-11-16
dedup_key: bug_fix:5844c78c15607576
memory_type: bug_fix
source_issue: 6400
---

# BUG #6400 【园区物管】维修申请详情，表决维护结果后的公示没在公示栏那显示出来



公示生成侧不动：表决结果公示(16) 仍挂在表决单上。
查询侧放开：维修申请详情公示区改传 relationApplyId/relationApplyNo，后端按「申请 → 该申请关联的表决单 → type16 公示」
关联反查，同时保留原 type15（挂维修申请）查询。

http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=6400

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->