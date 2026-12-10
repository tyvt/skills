# Monthly Report Submit bizCode Bug（记录）
Investigation of the 2026-12-10 defect where the C-end property monthly report submit API returned HTTP 400 because the frontend omitted a newly required bizCode.

## Root Cause
- `property/monthlyReport/submit` returned HTTP 400 with message "业务编码不能为空" (business code cannot be empty).
- Backend added a `bizCode` requirement, but `submitMonthlyReport(id)` in `src/api/monthlyReport.ts` still sent only `{ id: String(id) }` (lines 47-50).
- `doSubmit()` in `src/pages/monthly-report/form.vue` (lines 123-148) saves via `saveMonthlyReport({ id, saveType: '1', values })` then calls `submitMonthlyReport(id.value)`.

## Investigation State
- The correct bizCode needs to be found from the 苏住房G code or the menu table, then added to the submit call.
- Related repo 苏住房G is at D:/repository/苏住房G with source root zhi2-web-admin; dist folders polluted initial searches.
- Candidate Dameng DBs for the menu table include 苏住房测试 (dameng.v2.suzhufang.shiqu.suzhou.test.zhi.com:5236) and 苏住房dev (172.9.1.1:5236).
- 2026-12-10 worktree snapshot: D:/repository/苏住房防汛C端 checked out on dev, dirty=0, HEAD 45062cb9a44b.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "category": "software_bug",
  "name": "report_submit_bizcode",
  "source_extraction_id": "bd1aab26ed9b4a1182963e36d5cce83e",
  "version": 1,
  "memory_type": "entities"
}
-->