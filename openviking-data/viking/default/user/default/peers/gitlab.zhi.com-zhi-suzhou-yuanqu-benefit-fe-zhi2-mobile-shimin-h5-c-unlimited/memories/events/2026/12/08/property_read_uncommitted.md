# Summary
By 2026-12-08, zhi2-property read/unread backend changes were present but uncommitted and included in delivery: MsgController.java lines 43-69, MsgServiceImpl.java lines 79-193, AnnouncementVo.java line 25, readFlag 0=unread and 1=read, and POST /property/msg/read accepting List<Long> msgIds.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...vue`（局部渲染红点/筛选/批量标读，未改公共 NoticeList）。
16 | - zhi2-property 已读后端未提交（纳入交付）：`MsgController.java:43-69`、`MsgServiceImpl.java:79-193`、`AnnouncementVo.java:25`；readFlag 0未读/1已读；`POST /property/msg/read` 入参 `List<Long> msgIds`。...
...
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...dev-v0 `stash@{0}` 不动。
66 | - OpenViking 慢，失败即换 grep；plan_review 用 plan_path+workdir=前端仓。
67 | - `listProjectApply` projectId 空/查不到抛异常，endpoint 须前置判空。...

<!-- MEMORY_FIELDS
{
  "event_name": "property_read_uncommitted",
  "goal": "Record read backend",
  "summary": "By 2026-12-08, zhi2-property read/unread backend changes were present but uncommitted and included in delivery: MsgController.java lines 43-69, MsgServiceImpl.java lines 79-193, AnnouncementVo.java line 25, readFlag 0=unread and 1=read, and POST /property/msg/read accepting List<Long> msgIds.",
  "ranges": "13-14,40",
  "source_extraction_id": "632e910d388f4c1baa9abe6513848abd",
  "version": 1,
  "memory_type": "events"
}
-->