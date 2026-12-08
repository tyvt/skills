# Summary
On 2026-12-07, `AppropriateTable.vue` was updated to add a `detailIdKey` prop defaulting to `fundPlanDetailId`, use it instead of hardcoded `planDetailId` for the table row key, selection ID mapping, and delete ID lookup, and return early for falsy single IDs or empty ID arrays. `planChange/detail.vue` supplied `detailIdKey: 'fundPlanChangeDetailId'`.
# 2026-12-07 (Monday) ChatLog:
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: Now the edits. Let me read the exact current content of the two target regions before editing.
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: [cwd: resolvedFrom=D:\repository\苏州市房地产监测V3; cwdSource=workingDirectory.]
=== FILE: D:\repository\苏州市房地产监测V3\zhi2-web-admin\src\views\supervision\unblock\planChange\detail.vue (Lines 208-223 of 383) ===
[Notice: revision=3ed270e4f0539b173af27712b85f5794e0baa54256d443c8e797cff743712753; bytes=12491.]
208 |       return tab || this.tabList[0]
209 |     },
210 |     planChangeTableApis() {
211 |       if (this.formMode == 'add') {
212 |         return {}
213 |       }
214 |       return {
215 |         buildUrl: '/prefund/regBuild/selectListByFundPlanChange',
216 |         mainId: 'fundPlanChangeId',
217 |         saveUrl: '/prefund/changedetail/update',
218 |         addTableUrl: '/prefund/changedetail/add',
219 |         listUrl: '/prefund/changedetail/page'
220 |       }
221 |     },
222 |     // 是否禁用表单
223 |     contentInfo() {
[Notice: 16 items displayed; complete=false; TruncatedBy: worker-limit; nextOffset=224; omitted=160; matched=383; failed=0.]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: Now I'll make the edits. First `AppropriateTable.vue` — prop, row-key, selection map, delete handler.
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: The file D:\repository\苏州市房地产监测V3\zhi2-web-admin\src\views\supervision\unblock\plan\components\AppropriateTable.vue has been updated successfully.
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: The file D:\repository\苏州市房地产监测V3\zhi2-web-admin\src\views\supervision\unblock\plan\components\AppropriateTable.vue has been updated successfully.
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: The file D:\repository\苏州市房地产监测V3\zhi2-web-admin\src\views\supervision\unblock\plan\components\AppropriateTable.vue has been updated successfully.
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: The file D:\repository\苏州市房地产监测V3\zhi2-web-admin\src\views\supervision\unblock\planChange\detail.vue has been updated successfully.

<!-- MEMORY_FIELDS
{
  "event_name": "detail_key_fix",
  "goal": "fix detail deletion",
  "summary": "On 2026-12-07, `AppropriateTable.vue` was updated to add a `detailIdKey` prop defaulting to `fundPlanDetailId`, use it instead of hardcoded `planDetailId` for the table row key, selection ID mapping, and delete ID lookup, and return early for falsy single IDs or empty ID arrays. `planChange/detail.vue` supplied `detailIdKey: 'fundPlanChangeDetailId'`.",
  "ranges": "13-29",
  "source_extraction_id": "0e5be64a55224bdcab01edafc4f17a7c",
  "version": 1,
  "memory_type": "events"
}
-->