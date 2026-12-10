# Backtest Nine Metrics Refactor（记录）
The investment-push project changed the backtest HTML panel red box to nine screening-interval metrics on 2026-12-05.

## Requirements
- The user originally listed ten red-box items: screening interval, total sample days, buy count, XIRR, average holding-cost discount rate, marginal return on add-on funds, maximum drawdown, drawdown duration, trigger/non-trigger future return gap, and capital utilization; the first four were already defined, the last five lacked code and git-history definitions, and the user supplied the definitions.
- Add-on baseline/horizon, forward-return N, and capital-utilization presentation required concrete parameters; explicit defaults were applied with conditional user confirmation.
- This work item was distinct from fund_advice_conditions (buy/sell condition display) and backtest_metrics_update (return-metric simplification) on 2026-12-05.

## Implementation And Validation
- `backtest_html.py` implemented nine definitions, drawdown index tracking, forward-end trimming, interval low-depth scatter, and textContent rewriting; implementation, regeneration, agent-browser validation, py_compile, node --check passed, and the user confirmed.
- Metrics were computed by JS `simulateTradeStats` from ALL_DATA without persistence (XIRR:672, discount rate:704, fwdGap6m:755, max drawdown:823); panel data came from `market.duckdb`.
- Plan `3d2d7c9ba16b…` passed two reviews (78/100 then 82/100), was approved with manual confirmation and sha256 backfill; HTML was regenerated from the embedded ALL_DATA payload without a full backtest.
- On 2026-12-05 agent-browser switched to 000852 (CSI 1000): full sample 2,898 days and 238 buys changed to last three years 728 days and 123 points (copy became "123日"); copy and capital-utilization scatter changed with interval; screenshot `C:/Users/Administrator/AppData/Local/Temp/backtest-redbox-verify-20261205-110704.png` (1256×1263, 162KB) was added to the session.
- Full-sample readings: XIRR +3.3%, discount +24.3%, add-on marginal 6/12-month +20.9%/+18.1% (187 effective occurrences), max drawdown -26.6%, drawdown duration "unrecovered (to sample end 140 days)", trigger/nontrigger gap +9.8% (2,772 effective occurrences); unrecovered boolean copy and effective-sample annotations took effect.

<!-- MEMORY_FIELDS
{
  "category": "project",
  "name": "backtest_nine_metrics",
  "source_extraction_id": "b67e26fa3a8b4068af19a61cbc437b2a",
  "peer_id": "github.com-tyvt-fund",
  "version": 10,
  "memory_type": "entities"
}
-->