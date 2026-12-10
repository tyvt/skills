# Monthly Report C End（记录）
The C-end monthly report module in the 苏住房防汛C端 mobile H5 project lists reports, loads details, fills values, drafts locally, saves, and submits reports.

## Description
- Repository path is `D:\repository\苏住房防汛C端`; list page is `src/pages/monthly-report/index.vue` and form page is `src/pages/monthly-report/form.vue`.
- API file `src/api/monthlyReport.ts` exposes page/detail/save/saveDraft/submit endpoints plus monthly statistics page/detail endpoints under `property/monthlyReport` and `property/monthlyReportStat`.
- The submit API posts `property/monthlyReport/submit` with `id` and `busCode: 'monthlyReport'`; `MONTHLY_REPORT_BUS_CODE` is `monthlyReport`, matching SYS_MENU "物业管理信息月报表详情" MENU_ID `2094951571484495903` and the G-end route meta.busCode.
- Save API posts `property/monthlyReport/save`; ordinary `saveType='1'` makes the backend recalculate historical cumulative values.

## Form Behavior
- `initValues()` initializes leaf values from sections, converts null/undefined month/history values to empty strings, and merges cached values from `uni.getStorageSync(storageKey.value)`.
- `onMonthInput()` updates `monthValue` and, unless manually overridden, sets `historyValue` to `historyBaseValue + monthValue` for non-empty input; `onHistoryInput()` marks the item as manually overridden.
- `doDraft()` writes all values to local storage with `uni.setStorageSync(storageKey.value, values.value)` and shows "暂存成功"; it does not call the backend `saveDraft` endpoint.
- `doSubmit()` checks required month/history fields, calls `saveMonthlyReport({ id, saveType: '1', values })`, then `submitMonthlyReport(id)`, removes the local cache, shows "提交成功", and navigates back after 800 ms.

## List Behavior
- `src/pages/monthly-report/index.vue` shows the stats button only when `/v2.0/system/user/getInfo` permissions include `*:*:*` or `property:monthlyReportStat:list`.
- A row is submitted when `submitted` is `'1'`, `1`, or `'Y'`; unsubmitted rows show the "去填报" button linking to `/pages/monthly-report/form?id=<row.id>`.
- List API errors with code 400/403 or permission/no-permission messages show "没有访问权限，请联系管理员".

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "category": "software_module",
  "name": "monthly_report_c",
  "source_extraction_id": "2a97f6b9799344b3b472a2421b10ed8d",
  "version": 1,
  "memory_type": "entities"
}
-->