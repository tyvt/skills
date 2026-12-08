# Selfchart Migration
The fund repository's self-chart work replaces ECharts chart rendering in `backtest_html.py` with Canvas while preserving existing chart behavior.

## Scope And Status
- On 2026-12-07 a scan of 269 files found that only `D:\repository\fund\backtest_html.py` used ECharts, confirming the migration scope.
- The plan `D:\plan\fund\20261207-1158-canvas-selfchart.md` passed review with 88/100, zero P0 blockers, `approved_sha256` `859ea97d5f8712c31ee6066cd78105eea26c36e6891f8e211d487d5bd3f08a29`, and `approved_version` 1.
- The user selected "Confirm implementation (recommended)" on 2026-12-07; the assistant marked the plan approved and started implementation.

## Features To Preserve
- The chart legend says the blue line is the close price, green points are buy signals, and red points are sell signals; the x-axis uses days and supports the lower drag slider or date filtering.
- Existing chart helpers include `periodLabel`, `describeRange`, `filterSeries`, `formatSignedMoney`, `formatPct`, `aggregateSeries`, `buildStatsText`, and `buildSampleText`.
- `simulateTradeStats` uses `RISK_FREE_RATE = 0.024` and `TRADING_DAYS = 252`, filters valid close days, and computes sample days, buy count, return, annualized return, XIRR, Sharpe, max drawdown, Calmar, average cost discount, 6-month and 12-month marginal returns, drawdown days and unrecovered status, and 6-month forward-gap metrics.
- `aggregateSeries` returns `labels`, `closes`, `buyPoints`, `sellPoints`, `buyCount`, `sellCount`, `buyAmountTotal`, and `unit`; daily mode uses date labels and unit "day", while other granularities bucket by `periodKey`, keep the last close, count buy/sell days, and sum buy amounts.

## Advice Runtime
- Advice cards render from `DAILY_ADVICE_BY_CODE`; `syncAdviceCard` selects the active index code and calls `liveRefresh`.
- `refreshAdviceSidecar` fetches `stem + ADVICE_SIDECAR_SUFFIX`, assigns `body.byCode` into `DAILY_ADVICE_BY_CODE`, and calls `syncAdviceCard`; the sidecar refresh interval is 120000 ms and live refresh is 5000 ms.
- Event listeners handle index changes, period changes, apply and reset buttons, and window resize calls `chart.resize()`.

## Review Requirements
- `chart_canvas.js` needs guards for empty data, mismatched label/close lengths, NaN or infinite closes, a single point, out-of-range buy/sell points, and zoom/drag extremes, with e2e assertions.
- Validation must compare generated artifacts with generator output at file or behavior level and cover both `output/backtest/trade_inception_present.html` and temporary generator HTML in e2e checks and screenshots.
- Grep coverage should include "slider", "drag lower", "dataZoom", "echarts", "jsDelivr", and "bootcdn".

## Current Work
- On 2026-12-08, exploration began on adding a 200-day MA line to the backtest chart.
- Chart data flows from `_table_to_series`/`build_chart_payload` (dates, closes, buys, sells, buy_amounts) through `filterSeries` and `aggregateSeries` (DEFAULT_GRANULARITY='day', GRANULARITY_LABELS year/month/day) to `chart.setOption`.

<!-- MEMORY_FIELDS
{
  "category": "project",
  "name": "selfchart_migration",
  "source_extraction_id": "074fd358f2944a008fead2d833acd880",
  "peer_id": "github.com-tyvt-fund",
  "version": 2,
  "memory_type": "entities"
}
-->