# Summary
As of 2026-12-08, zhi2-property announcement read/unread backend changes were uncommitted but included for delivery; readFlag used 0 for unread and 1 for read, and POST /property/msg/read accepted List<Long> msgIds.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...vue`（局部渲染红点/筛选/批量标读，未改公共 NoticeList）。
16 | - zhi2-property 已读后端未提交（纳入交付）：`MsgController.java:43-69`、`MsgServiceImpl.java:79-193`、`AnnouncementVo.java:25`；readFlag 0未读/1已读；`POST /property/msg/read` 入参 `List<Long> msgIds`。...
...
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...dev-v0 `stash@{0}` 不动。
66 | - OpenViking 慢，失败即换 grep；plan_review 用 plan_path+workdir=前端仓。
67 | - `listProjectApply` projectId 空/查不到抛异常，endpoint 须前置判空。...

<!-- MEMORY_FIELDS
{
  "event_name": "read_backend_contract",
  "goal": "Record read API",
  "summary": "As of 2026-12-08, zhi2-property announcement read/unread backend changes were uncommitted but included for delivery; readFlag used 0 for unread and 1 for read, and POST /property/msg/read accepted List<Long> msgIds.",
  "ranges": "17-18,41",
  "source_extraction_id": "18da1e89446b4a50af46f77a51f625b8",
  "version": 1,
  "memory_type": "events"
}
-->