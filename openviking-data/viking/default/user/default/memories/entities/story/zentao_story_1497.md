# ZenTao Story 1497
ZenTao story 1497 tracks C-end public-notice push, read/unread handling, and business-specific jump behavior for the housing community announcement flow.

## Source Comments
- On 2026-11-25, zting said maintenance-fund functionality is grouped by maintenance application while announcements are linked to maintenance projects; after confirming with Caihong, the condition became current user's associated maintenance projects' associated maintenance applications, with a popup when multiple maintenance applications exist.
- On 2026-12-07, llh said filtering was implemented but hidden on the frontend, and the remaining work was C-end push after approval, announcement read/unread design, and business-specific jump pages.
- The assistant treated ZenTao comment 106206 as authoritative over handoff document line 23 about ④⑤⑦⑨⑩ detail pages reusing the aggregate API.

## Push And Read Requirements
- After backend approval of a public notice, the system must trigger a C-end push request to Personal Center messages and Community Announcements.
- After approval, the system must push the announcement to the announcement list and push the corresponding business system message to the message list.
- The community announcement list must add read/unread design.

## Jump Requirements
- ⑥ Owner committee election results jump to the corresponding election voting result statistics page; backend source is "业主自治 - 业委会管理 - 业委会选举 - 业委会选举表决".
- ⑧ Elevator addition applications jump to the corresponding voting result statistics page "业主表决-已结束的表决列表-结果统计页面"; the park currently lacks this business but the feature still needs to be complete.
- ⑩ Vote result announcements jump to the corresponding voting result statistics page "业主表决-已结束的表决列表-结果统计页面".
- ② Budget and ③ final-account maintenance-fund usage announcements jump to corresponding budget/final-account statistics pages, but those features are under development (ZenTao story 1402) and were marked as needing a product decision.


<!-- MEMORY_FIELDS
{
  "category": "story",
  "name": "zentao_story_1497",
  "source_extraction_id": "6214521558f54bb8af3442cd05b9aa8d",
  "version": 1,
  "memory_type": "entities"
}
-->