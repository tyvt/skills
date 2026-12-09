# ZenTao Task 3229
ZenTao task 3229 is a Huishan Property system-wide optimization task for custom display of list fields, assigned to tiany and currently waiting.

## Task Metadata
- Link: `http://zentao-biz.zhi.com/index.php?m=task&f=view&id=3229`.
- Exact title: 【惠山物管】系统全局优化——列表字段自定义显示.
- Status wait; type devel; parent 0; description empty; project 193; execution 194; linked story 1639; assigned to and opened by tiany.
- Actions: opened and assigned by tiany at 2026-12-09 09:37:54; warningmessage by feijun at 2026-12-09 10:05:23 with an empty comment.
- Task 3229 handoff details are stored in entity `task_3229_handoff`.

## Requirements
- The user stated that not all fields can be configured at once, but individual function lists can be customized, and this method must be followed; the requirement is per-list customization, not global one-time configuration.
- Add the "自定义列表显示" button to all list pages, including shared templates, inline templates, and custom configuration override pages; refer to mixins.
- Acceptance requires all three page types to have the button, live verification, user confirmation, then commit/push and Zentao writeback with screenshots; the frontend validation gate is mandatory.
- Task 3229 is linked to story 1639; story and spec details are stored in entities `story_1639_display` and `spec_1667`.

## Implementation
- The user chose phased implementation (shared templates first, then inline pages) and confirmed implementation.
- Completed phase 1: `mixins/ListTemplate.js:5` toolbar renders configButton with a dedup guard for label "自定义列表显示"; `mixins/table.js:79` tableId gained a route-path fallback and `mixins/table.js:164` operationButtons defaults to adding configButton.
- Completed phase 2: `codemod3229.js` processed 168 inline targets, injecting configButton into 76 own operationButtons, changing 70 `v-for column in columns` loops to `displayColumns`, and fixing 5 conditional-return pages.
- vue-template-compiler reported 0 template errors; final checks showed 0 own-definition inline pages missing configButton and 0 changed files still rendering `in columns`; git diff showed 108 files, 192 insertions, 104 deletions.

## Verification State
- On 2026-12-09, live agent-browser verification of page 1 (inline template) was completed at `http://localhost:8120/#/ShFund/xqgll/business/parking/parkingSpace`: the "自定义列表显示" button opened "列显示与排序" with 10 initially checked boxes (序号, 单据编号, 车位号, 物业管理区域名称, 产权类型, 车位类型, 地上/地下, 车位用途, 车位位置, 业务状态) and 重置/保存 buttons; a voting-deadline popup with 暂不处理/申请延期 covered the button and was dismissed by clicking 暂不处理 repeatedly in stacked dialogs; unchecking 车位用途 failed because it was not visible in the scroll area; screenshots `dialog1.png` and `config-dialog-20261209-104500.png` were saved.
- Unchecking 单据编号 and saving removed the column from table headers and changed column order, confirming persistence; on reopening, 单据编号 remained unchecked, and clicking 重置 restored it to checked before saving, confirming reset — the page 1 flow (button → dialog → uncheck → save → hide → reset) was fully verified.
- Page 2 (shared template) route `http://localhost:8120/#/ShFund/xqgll/business/parking/parkingSpace` had shown the button and "惠山区物业管理综合服务平台", but the route guard bounced back; the agent planned to use UI menu "更多功能". User confirmation, commit/push, Zentao writeback with screenshots, and cleanup were still pending in that note.
- On 2026-12-09, page 3 custom-override route `http://localhost:8120/#/ShFund/xqgll/business/venueLeaseContractFiling` was marked Done and showed the "自定义列表显示" button; its "列显示与排序" dialog displayed checked "序号" and "物业管理区域名称" checkboxes after the button click point was covered by the dialog wrapper.
- On 2026-12-09, the assistant stated that all three page types had been verified with the button and dialog and planned final timestamped evidence screenshots in `$env:TEMP`.

<!-- MEMORY_FIELDS
{
  "category": "zentao_task",
  "name": "zentao_task_3229",
  "source_extraction_id": "748827b492384189b6c34f2f0a091299",
  "version": 4,
  "memory_type": "entities"
}
-->