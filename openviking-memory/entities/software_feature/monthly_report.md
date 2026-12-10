# Monthly Report Feature (物业管理信息月报表)
Property management information monthly report feature in the Su Housing (苏住房) backend and admin frontend; task 2294 added draft saving and xlsx export.

## Locations
- Backend module `zhi2-property-server`, controller `MonthlyReportController.java` under package `com.zhishu.property.monthlyReport`.
- Admin frontend detail page `zhi2-web-admin/src/views/publicQuery/monthlyReport/detail.vue`.
- The detail page loads data through POST `/property/monthlyReport/detail` with an `id` parameter.
- Existing generate endpoint POST `/v2.0/property/monthlyReport/generate` calls `monthlyReportService.generateByMonth(reportMonth)`.

## Draft Save and Export
- Task 2294 (【苏住房】物业管理信息月报表支持暂存、导出) added draft saving and export support.
- POST `/v2.0/property/monthlyReport/saveDraft` saves without checking required-field completeness; validation happens only on submit; uses `MonthlyReportSaveDto` and permission `property:monthlyReport:edit`.
- POST `/v2.0/property/monthlyReport/export` exports monthly report information as xlsx in any approval status; uses permission `property:monthlyReport:export`.
- `assembleReportVo` was extracted so export and detail are assembled from the same source.
- `MonthlyReportExcelUtil` gained a `writeExport` method.

## Related Work
- Commits `9eda02aa` and `37e76ae4` reference task 2294; commit `8fb06ce` references a task 2295 monthly report draft/export submodule pointer update.
- The workspace under investigation was `D:\repository\苏住房防汛C端`.


<!-- MEMORY_FIELDS
{
  "category": "software_feature",
  "name": "monthly_report",
  "source_extraction_id": "fe90b5ff7ddd4f57bdd06432480e5ffb",
  "version": 1,
  "memory_type": "entities"
}
-->