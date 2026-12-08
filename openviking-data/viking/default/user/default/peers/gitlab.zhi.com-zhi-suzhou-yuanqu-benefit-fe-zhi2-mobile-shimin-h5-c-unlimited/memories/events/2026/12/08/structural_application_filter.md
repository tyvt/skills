# Summary
On 2026-12-08, Dameng direct queries showed rows with `MAINTENANCE_PROJECT_CODE IS NULL` were all `biz=0/the=1`, while `listProjectApply` required `IS NULL + BIZ_STATE='2' (FINISHED) + THE_STATE='0' (VALID)` at `MaintenanceApplyServiceImpl.java:212-234`, `FlowableConstants.java:79`, and `DataConstants.java:23`; therefore no row matched and `listProjectApply` returned `[]` for any projectId, a structural data limitation rather than a code defect.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...17 | 2. **列表空是结构性数据限制（非代码缺陷）**：达梦直查 `ZHISHU_MAINTENANCE.MAINTENANCE_APPLY` 全库分布——`MAINTENANCE_PROJECT_CODE IS NULL`（UNLINKED）的行 **全部** 是 `biz=0/the=1`，而 `listProjectApply` 过滤为 `IS NULL + BIZ_STATE='2'(FINISHED) + THE_STATE='0'(VALID)`（`MaintenanceApplyServiceImpl.java:212-234`，常量 `FlowableConstants.java:79` / `DataConstants.java:23`）→ **全库 0 行命中**，`listProjectApply` 对任何 projectId 都返回 `[]`。...

<!-- MEMORY_FIELDS
{
  "event_name": "structural_application_filter",
  "goal": "classify empty list",
  "summary": "On 2026-12-08, Dameng direct queries showed rows with `MAINTENANCE_PROJECT_CODE IS NULL` were all `biz=0/the=1`, while `listProjectApply` required `IS NULL + BIZ_STATE='2' (FINISHED) + THE_STATE='0' (VALID)` at `MaintenanceApplyServiceImpl.java:212-234`, `FlowableConstants.java:79`, and `DataConstants.java:23`; therefore no row matched and `listProjectApply` returned `[]` for any projectId, a structural data limitation rather than a code defect.",
  "ranges": "17-18",
  "source_extraction_id": "607894f853b14917bfb3efb737db2f55",
  "version": 1,
  "memory_type": "events"
}
-->