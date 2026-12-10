# Monthly Report G End（记录）
The G-end monthly report detail page in 苏住房G zhi2-web-admin is the reference implementation for report saving, draft persistence, import modes, and export behavior.

## Description
- Repository path is `D:\repository\苏住房G\zhi2-web-admin`; reference detail page is `src/views/publicQuery/monthlyReport/detail.vue`.
- Normal save posts `/property/monthlyReport/save` with `id`, `saveType`, and `values`; it validates required leaf values with `validateLeafValues()` and resets `saveType` to `'1'` after saving.
- `saveType='1'` means ordinary save or current-month import with backend recalculation; `saveType='2'` means import all data without recalculation.

## Draft Behavior
- `handleSaveDraft()` posts `/property/monthlyReport/saveDraft` with `id`, `saveType: '1'`, and `values`, using the same parameters as formal save.
- Draft saving does not validate required completeness and allows half-finished values to be stored.
- Draft saving does not change document state; `BIZ_STATE` remains pending submission, and the page refreshes detail after success to get backend-recalculated historical cumulative values.

## Related Behavior
- The list page uses dictionary `monthly_report_submitted` for submitted status and displays the latest submit time.
- Export is available for any document status and is controlled only by a permission point; failed downloads fall back to the filename `月报信息.xlsx`.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "category": "software_module",
  "name": "monthly_report_g",
  "source_extraction_id": "2a97f6b9799344b3b472a2421b10ed8d",
  "version": 1,
  "memory_type": "entities"
}
-->