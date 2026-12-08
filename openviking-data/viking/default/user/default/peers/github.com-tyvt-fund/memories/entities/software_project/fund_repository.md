# Fund Repository
The fund repository is the investment-push Python project at D:\repository\fund with backtest scripts, trading-panel HTML artifacts, and tests.

## Repository and Index Setup
- Working tree `D:\repository\fund`; `origin` `https://github.com/tyvt/fund` (fetch/push); Git credentials `wincred`; on 2026-12-07 `master` tracked `origin/master`, with `backtest_html.py` and `web/advice_engine.js` tracked.
- No build flow: no root `package.json`, npm build, Makefile, or packaging flow; pure HTML/JS/Python, confirmed 2026-12-07.
- `config/indices.py`: price indices `H30269` CSI Dividend Low Volatility, `000922` CSI Dividend, `930955` Dividend Low Volatility 100; total-return codes `H20269`, `H00922`, `H20955` via `get_dividend_total_return_code`.
- It also defines `KC50_INDEX` (`000688`, STAR 50), `CYB_INDEX` (`399006`, ChiNext), `NDX_INDEX` (`NDX`, Nasdaq 100; from 2010-01-01), `SPX_INDEX` (`SPX`, S&P 500; from 2013-01-01), `CN_BROAD_INDICES` as STAR 50, and `US_INDEX_KEYS` as (`ndx`, `spx`).
- `select_indices(codes=None)` returns all `INDICES` with no codes, known entries in requested order otherwise, and raises `ValueError` for unknown codes.

## Artifacts and Tests
- On 2026-12-07 `DATA_SOURCES.md:179` switched ECharts from jsDelivr to `https://cdn.bootcdn.net/ajax/libs/echarts/5.6.0/echarts.min.js` for `backtest_html.py` and `backtest_report.py` inline charts, and the CDN was updated again later that day during the Canvas self-chart migration; `advice_history.sqlite` was 36,864 bytes with `basis` 7 rows/5,225 JSON bytes, `config` 8 rows/2,096 JSON bytes, and `meta` 2 rows/66 JSON bytes, with about 7.4 KB core JSON negligible in about 830 KB HTML.
- `tests/test_us_trend_fuse_dca.py` is the US trend-fuse DCA test; `docs/backtest_validation.md` recorded prior validation conclusions and was untracked during 2026-12-07 work; `scripts/ablation_price_gate.py` details are in the price_gate_ablation entity; `backtest_trade_signals.py:971` is the dividend trading-panel chart price-column location; `output/backtest/trade_inception_present.html` is the trading-panel artifact; `tests/test_backtest_html.py` tests it.
- On 2026-12-08 `tests/test_backtest_html.py` (441 lines) contained daily-advice tests: `test_build_advice_by_date_per_day` (L381) checks 399006 changePct None/+10%/-10% and mult 1.0/<1.0/>1.0 with 000001 mult None; `test_build_advice_by_date_recompute_and_lookback` (L404) checks low-point recompute with lookback 2; `test_render_html_advice_tooltip_hooks_by_date` (L425) checks `const ADVICE_BY_DATE`, `tipLines: function (date)`, and `buildAdviceTipLines(code, date)` hooks.
- On 2026-12-08 `output/backtest/trade_inception_present.html` uses a custom Canvas `SelfChart`; `setOption` receives `title`, `labels`, `closes`, `ma200`, `buyPoints`, `sellPoints`; `DEFAULT_GRANULARITY` is `day`; the tooltip shows AdviceEngine tip lines when a current card matches the selected code and otherwise falls back to date, close, and MA200; `buildStatsText` separately formats XIRR, holding-cost average, holding-cost discount, maximum drawdown, drawdown duration, and triggered-vs-non-triggered subsequent gap, while `buildSampleText` formats sample days and buy count.

## Current Worktree State
- Detailed intraday warning and HTML refresh workflow are tracked in the intraday_warning and html_refresh entities.
- On 2026-12-08 untracked files: `scripts/ablation_b_gate.py`, `scripts/ablation_price_gate.py`, `scripts/ablation_cyb_dual.py`, `scripts/ablation_cyb_monthly_take_profit.py`, `scripts/ablation_cyb_sell_sensitivity.py`, `_review.json`, `v!`, and `x`.
- On 2026-12-08 modified files: `README.md`, `cn_broad_signal.py`, `config/cn_broad.py`, `config/cyb.py`, `cyb_signal.py`, `export_advice_sqlite.py`, `tests/test_sell_a_plan.py`, and `valuation_trend_sell.py`.
- On 2026-12-08 deleted files: `.cursor\rules\backtest-after-threshold-change.mdc`, `.cursor\rules\no-test-push.mdc`, `.cursor\rules\tdai-memory.mdc`, and `.plan\2026-11-17-sell-rules-fix.md`.

<!-- MEMORY_FIELDS
{
  "category": "software_project",
  "name": "fund_repository",
  "peer_id": "github.com-tyvt-fund",
  "source_extraction_id": "2bad360c24cf4e58ab82b7dbffc46037",
  "version": 45,
  "memory_type": "entities"
}
-->