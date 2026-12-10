# Market Monitor Trend Similarity E2E Spec（记录）
Playwright E2E spec for the market-monitor trend dashboard, covering structure checks and pixel similarity against a ZenTao baseline.
## Description
- The spec is described as "禅道3239 趋势大屏 E2E：结构 + 像素相似度（对比禅道基准图 26538）".
- It targets REGION '/market-monitor' and compares a 1920x1080 trend chart view; CROP is x=15, y=225, width=1890, height=840.
- The comparison focuses on y=225..1065 to avoid top-bar realtime clock and KPI number differences.
- It uses pixelmatch threshold=0.1 and requires similarity >= 98% with FLOOR=98.
## Baseline And Execution
- The baseline is tests/e2e/fixtures/market-monitor/trend-1920.png, described as a ZenTao task3239 attachment with baseline image 26538.
- The run command is PLAYWRIGHT_BASE_URL=http://127.0.0.1:8092 npx playwright test tests/e2e/market-monitor-trend-similarity.spec.ts.
- The report directory is test-results/mm-trend-similarity/.
## Test Flow
- openTrend sets viewport to 1920x1080, opens /index.html#/market-monitor with waitUntil networkidle, waits for .mm-dashboard, clicks the '趋势大屏' switch, waits for .qc9-grid, then waits 1600 ms for echarts animation.
- The structure test is named "趋势大屏结构：三列 × 三行图表 + 切换双向生效 + 零报错" and checks .qc9-col count 3, .qc9-row count 9, nine canvas elements, titles '批准销售', '商品房销售', '存量房销售', and chips '套数', '面积', '均价'.
- It verifies bidirectional switching by clicking '数据大屏', expecting '商品住房' and no .qc9-grid, then clicking '趋势大屏' and expecting .qc9-grid; it collects pageerror and console errors and expects zero errors.
- The visual test is named "趋势大屏视觉相似度 >= 98%（对比禅道基准 preivew-after-1920）"; after openTrend it takes a PNG screenshot and starts writing it to the report directory, but the supplied excerpt is truncated before the comparison logic.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi2-web-admin-h5-g-unlimited",
  "category": "test_spec",
  "name": "trend_similarity_e2e",
  "source_extraction_id": "567e156db46f48f99c88b5642eb07d33",
  "version": 1,
  "memory_type": "entities"
}
-->