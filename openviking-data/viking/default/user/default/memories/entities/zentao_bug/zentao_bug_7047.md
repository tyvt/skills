# ZenTao Bug 7047
Card for the 惠山二期G zhi2-web-admin-h5 owner-account opening-detail pagination defect and its 2026-11-27 closure.

## Defect and Cause
- Link `http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=7047`; title `【惠山物业】业主账户开户详情：新增开户明细页无分页，放大/缩小分辨率都不显示`.
- Chain `bug7047-新增开户明细分页` had no maxHops; target: ScopeSelectDialog.vue pagination fix → frontend validation-gate evidence → user confirmation → ZenTao resolved+fixed; on 2026-11-27 unfinished items were cleared and the chain ended after the frontend validation gate confirmed the existing-fix attribution.
- Decisive cause: commit `b95646281` "泰兴生产-新增开户明细，缺少分页控件" changed only `ScopeSelectDialog.vue` (+7/-53) and addressed the same issue as bug 7047.
- Fix in place: source `:23` `<zs-pagination v-show="total > 0" :total="total">`; `:396-399` fallbacks `response.rows || response.data?.rows || []`, `Number(response.total ?? response.data?.total)`, `responseTotal > 0 ? responseTotal : rows.length`; package `ScopeSelectDialog-BxBMa94r.js` on 8120 contained it.
- Disproved: commit `20cf91a66` regression moved zs-pagination into table-wrap and set CSS `flex-shrink:0`; hop4 DOM/live test disproved CSS clipping (`total=8` changed display `none`→`flex`, rendered `共8条记录`, `clientHeight===scrollHeight`); hop9 disproved old-deployment theory.

## Validation and Deviations
- Filed detail id=100 "开户明细" had 10 real rows (room numbers 101/102/201…) and complete pagination (692 records, 10/page, pages 1-6…70, prev/next, go-to-page); evidence `bug7047-pagination-20261127-124047.png` (`C:/Users/Administrator/AppData/Local/Temp/zentao-7047/`) passed user confirmation.
- Original 8-row no-pagination case could not be reproduced end-to-end: 隆舜园 (projectId=2108129383671762946) and 疑隆苑园 (2125417978386280449) `generateHousesForOpenAccList` returned 0 rows because test data had no houses; this was truthfully stated in a ZenTao comment.
- API shape was flat `{total:"0",rows:[],code,msg,costMap}` with no `data` wrapper and string `total`; current test data were 0-row drafts.
- Entry: edit page id=109 detail area "新增" opened ScopeSelectDialog list view directly without saving or jumping to edit; list view `cardValue==1` used the getTable path.
- ZenTao screenshot scenario: list view had 8 rows but no pagination; dialog VM followed `$parent` to parent3 `tableList` with `total=0` and `queryParams.pageSize=10`; current code should set `total=8` and display it.

## Writeback and Delivery
- On 2026-11-27 evidence image got fileID=24779; bug was originally active with no prior writeback; openedBy=fuxiachao, product=17, project=193, execution=194.
- Transaction sequence: session → begin → UPDATE bug → INSERT action with embedded evidence image → attach file → review → commit → close; `zt_bug` became status=resolved, resolution=fixed, resolvedBy=tiany, resolvedDate stored, assignedTo=fuxiachao (creator); latest action=tiany resolved; fileID=24779 attached.
- No source changes: submodule git status was clean; fix was carried by existing commit `b95646281` and deployment, so no commit/push was needed; `zentao-7047` process directory was deleted (4 screenshots + comment file), browser session closed, `/tmp` historical artifacts gone.

## Audit Status
- Audit status: valid; last checked 2026-11-29T06:48:45+08:00; verdict confirmed the ScopeSelectDialog.vue pagination fix was in place.

<!-- MEMORY_FIELDS
{
  "category": "zentao_bug",
  "name": "zentao_bug_7047",
  "source_extraction_id": "911bc39cb37a4f3790b57b6fb4dab16f",
  "version": 7,
  "memory_type": "entities"
}
-->