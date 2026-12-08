# Suzhou Housing Flood-Control C-End
Frontend project for the Suzhou housing flood-control C-end (苏住房防汛C端) at D:\repository\苏住房防汛C端, served locally at http://localhost:8187/#/.

## Description
- uni-app/Vue3 H5 plus miniprogram frontend; on 2026-12-08 the dev branch was checked out with a clean worktree.
- The local test site depends on external 苏服办 login and gateway access.

## Monthly Report Feature
- pages.json defines four monthly-report pages: pages/monthly-report/index (物业管理信息月报), stats (统计详情), detail (详情), and form (填报).
- src/api/monthlyReport.ts exposes property/monthlyReport/page, detail, save, saveDraft, submit and property/monthlyReportStat/page, detail; saveType='1' triggers history-accumulation recalculation, saveDraft is not declared by the backend so mobile uses local storage, and submit takes only id.
- E2E coverage lives in tests/e2e/monthly-report-3098.spec.ts.

## Verification Constraint
- On 2026-12-08 browser reproduction on localhost:8187 was blocked because the external 苏服办 gateway POST https://ydzt.jszwfw.gov.cn/api-gateway/jpaas-jags-server/interface/gateway.do (interface_id szffluzm-yhcq) failed with Network Error ("苏服办登录失败", "loadMenu error"); DB evidence and screenshots were used instead.


<!-- MEMORY_FIELDS
{
  "category": "project",
  "name": "suzhufang_flood_control",
  "source_extraction_id": "a43dadf8eea14218871cd4a86c4131e6",
  "version": 1,
  "memory_type": "entities"
}
-->