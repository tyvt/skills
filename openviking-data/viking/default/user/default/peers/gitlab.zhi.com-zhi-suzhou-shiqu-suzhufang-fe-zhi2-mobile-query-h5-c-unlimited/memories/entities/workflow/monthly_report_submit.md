# Monthly Report Submit Workflow（记录）


# Monthly Report Submit Workflow
The monthly report submit workflow is the C-end and backend path for submitting a monthly report into the Flowable approval process.

## Backend Path
- `MonthlyReportController` exposes `POST /property/monthlyReport/submit`, guarded by `property:monthlyReport:submit`, with `submit(@RequestBody @Validated SubmitInfoDto dto)` calling `monthlyReportService.submit(dto)`.
- `MonthlyReportServiceImpl.submit` validates the id, report existence, `PENDING_SUBMIT` state, configured `deptId`, and completion of all required monthly-report items before approval starts.
- The service sets `dto.deptId` from `report.deptId` and `dto.submitTittle` from `report.reportName`, then calls `remoteFlowDefinitionService.startProcessInstance(dto, SecurityConstants.FROM_SOURCE)`.
- After process start, the service sets submit/update timestamps and `updateUser`, and uses `submitInfoVo.endTime` to choose `FINISHED/FINISHED` or `READ_COMMITTED/IN_APPROVAL`.

## DTO And Flow Validation
- `SubmitInfoDto` is in `com.zhishu.flowable.api.domain.dto`; its business-code field is `busCode`, not `bizCode`, and `id` is the only field shown with `@NotNull`.
- Other `SubmitInfoDto` fields include `path`, `deptId`, `submitTittle`, `procDefId`, `variables`, `startUserId`, `startUserName`, and `oldTaskId`.
- `FlowDefinitionServiceImpl.startProcessInstance` fails with the business-code-empty error (`业务编码不能为空`) when `dto.getBusCode()` is empty, fails with the department-empty error (`归属机构不能为空`) when `deptId` is empty, and looks up `SYS_FLOW_CONFIG` by `busCode`.
- A queried `ZHISHU_FLOWABLE.SYS_FLOW_CONFIG` dataset contained only `AQYB` for `/safety/electrocar/report/submit`, flow name `电动车安全工作月报` (electric vehicle safety work monthly report), created `2026-12-01 14:44:40`.

## Frontend State And Finding
- C-end source is `D:\repository\苏住房防汛C端`; backend source is `D:\repository\苏住房后端`.
- As inspected on 2026-12-10, `src/api/monthlyReport.ts` sends `POST property/monthlyReport/submit` with only `{ id: String(id) }`, so it does not include `busCode`.
- As inspected on 2026-12-10, `src/api/common.js` defines a `busCodes` map for attachment APIs, but no monthly-report code was shown in that map.
- Queries for flow config by the monthly-report submit API returned 0 rows, and the compiled monthly-report asset had no `busCode` pattern.
- The inspected backend submit method did not derive `busCode`, so the submit will be rejected by flow validation unless a `busCode` is supplied or derived before `startProcessInstance`.


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "category": "workflow",
  "name": "monthly_report_submit",
  "source_extraction_id": "ab0d2580148e42dc88c59618e84e15b5",
  "version": 1,
  "memory_type": "entities"
}
-->