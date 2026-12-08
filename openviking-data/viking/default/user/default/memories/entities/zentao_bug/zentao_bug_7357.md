# ZenTao Bug 7357: Site Survey Management Blank Page
Bug 7357 was a ZenTao code error where clicking Site Survey Management (现场踏勘管理) opened a blank page in Gusu maintenance fund management; on 2026-12-08 the fix was verified locally and the page rendered fully, but ZenTao status was not written back in that session.
## Basic Information
- Reported by zszhangguojian on 2026-12-08 15:00:24 and assigned to tiany at the same time; deadline 2026-12-09.
- Type codeerror, severity 1, priority 1, status active.
- Project 259, product 17, module 432 (site survey management), execution 260, task 2903.
- ZenTao link: http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=7357.
## Reproduction And Evidence
- Reproduce by clicking 现场踏勘管理 (Site Survey Management); result is a blank page; expected behavior was not filled in.
- Screenshot evidence: file 26251 (image.png) attached to bug 7357; no zt_action comment was recorded for this bug.
## Local Fix Verification
- On 2026-12-08, after solving the login captcha to access http://localhost:8167/, #/maintenance/maintainanceProject/dispatch rendered fully: search form, '现场踏勘管理列表' table with row TKPD20261204000001, and '共 1 条记录', with no console errors.
- Verification screenshot: C:/Users/Administrator/AppData/Local/Temp/zentao-7357/dispatch-fixed-20261208-154340.png; the main content area was confirmed non-blank and the bug was considered fixed locally.

<!-- MEMORY_FIELDS
{
  "category": "zentao_bug",
  "name": "zentao_bug_7357",
  "source_extraction_id": "91bcafb41ade42058ed945114771d645",
  "version": 2,
  "memory_type": "entities"
}
-->