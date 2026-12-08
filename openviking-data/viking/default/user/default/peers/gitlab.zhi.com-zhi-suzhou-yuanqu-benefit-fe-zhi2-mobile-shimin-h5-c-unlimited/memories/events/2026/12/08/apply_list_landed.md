# Summary
By 2026-12-08, hop2 had already written src/pages_sinking_fund/api.js with fetchProjectApplyList calling GET /autonomy/publicity/owner/listProjectApply and src/pages_sinking_fund/apply-list.vue with projectId/stage inputs, single-result direct navigation, multiple-result showActionSheet, and card taps through onCardTap.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...用户三项确认（实施+已读UI+后端分支 yuanqu-wg），禁止再问。
14 | - hop1 后端 msgUrl：`zhi2-autonomy/.../PublicityMaintenanceCallBackServiceImpl.java:72-112`，概算逐字不变、预算(1)→Y/决算(3)→J、用 relBusinessId 生成 `/pages_sinking_fund/apply-list?projectId=<id>&stage=Y|J`。
15 | - hop2 前端 4 文件（已落盘，勿重做）：`园区V2H5/src/pages_sinking_fund/api.js`（fetchProjectApplyList→GET /autonomy/publicity/owner/listProjectApply）、`apply-list.vue`（projectId/stage 入参、单条直跳/多条 showActionSheet、@tap onCardTap）、`src/api/property.js`（announcementRead）、`src/pages_common/announcement/index....
...
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...java:72-112`。
51 | - 已改前端(hop2)：`园区V2H5/src/pages_sinking_fund/{api.js,apply-list.vue}`、`src/api/property.js`、`src/pages_common/announcement/index.vue`。
52 | - 待改后端：`D:\\repository\\estate-manage\\zhi2-autonomy\\zhi2-autonomy-server\\....

<!-- MEMORY_FIELDS
{
  "event_name": "apply_list_landed",
  "goal": "Land apply list UI",
  "summary": "By 2026-12-08, hop2 had already written src/pages_sinking_fund/api.js with fetchProjectApplyList calling GET /autonomy/publicity/owner/listProjectApply and src/pages_sinking_fund/apply-list.vue with projectId/stage inputs, single-result direct navigation, multiple-result showActionSheet, and card taps through onCardTap.",
  "ranges": "9-12,29-30",
  "source_extraction_id": "632e910d388f4c1baa9abe6513848abd",
  "version": 1,
  "memory_type": "events"
}
-->