# Backtest Panel Logic（记录）
The backtest panel generates daily advice cards and chart data for the fund repository's trade and buy backtests.

## Daily Advice Signals
- Generated report `output/backtest/trade_inception_present.html` renders daily advice cards client-side from `DAILY_ADVICE_BY_CODE`.
- On 2026-12-07 the sidecar `output/backtest/trade_inception_present_advice.json` was keyed by code with fields `code`, `name`, `title`, `signal`, `signalClass`, `changePct`, `mult`, `amount`, `reason`, `priceDisplay`, `conditions`, `tencentSymbol`.
- In the daily advice-card logic, buy requires interest-rate differential percentile >=20% and PE percentile <=90%; otherwise the signal is watch.
- The drawdown multiplier rises with drawdown: >20% is 3x, >10% is 2x, else 1x; the multiplier row appears only for buy signals and its pass state compares the displayed multiplier with the drawdown tier.
- On 2026-12-07 the stated next-change requirement was 2x/3x at 20%/30% with display in two places; step 3 adds a drawdown-add-on display row for CYB/STAR signals after score calculation so cn_broad score/need/is_buy stay unchanged (in progress on 2026-12-07).

## Amount And Tooling
- `buy_amount_config.py:119-139` on 2026-12-07 set `buy_amount` from `resolve_change_scaled_amount` when `BUY_AMOUNT_CHANGE_SCALE_ENABLED`, otherwise from `effective_base`, appending `buy_amount_line` through change-scaled, live-price, or static formatters; `format_backtest_amount_note` was to take current drawdown and multiplier inputs and print the current multiplier (for example "当前x倍") with assertions.
- Info icons show rule text via CSS `::after { content: attr(data-tip) }` tooltip with only `data-tip` and no `title`, avoiding duplicate native tooltips.
- On 2026-12-07 a configurable drawdown add-on ladder began with `config/dividend.py` updated and `valuation_trend_sell.py`'s multiplier function changed to call `get_addon_ladder`.

## Return Caliber
- Dividend backtests use `total_return_close` for return/valuation math: `dividend_data.py:188-221` gets the full-return code via `get_dividend_total_return_code()` and renames history close to `total_return_close`, attached to the panel at `dividend_data.py:168`.
- Valuation/return calculations pass `valuation_price_col="total_return_close"` at `backtest_trade_signals.py:561,574`, `buy_amount_ranking.py:129`, and `backtest_break_even.py:151`, equivalent to automatic dividend reinvestment and consistent with the prior audit_status valid conclusion, while the DCA path at `backtest_buy_signals.py:616-618` does not pass `valuation_price_col` so `_simulate_dca_returns` falls back to `price_col="close"` (price index); not all entry points uniformly use full return.
- The buy-signal chart path uses `panel["close"]` via `backtest_html.py:288-324` `_table_to_series` (also `backtest_buy_signals.py:864`); Tencent intraday prices use `fields[3]` via `backtest_html.py:1027-1041` `parseTencentLine`, and non-trading fallback is previous close `priceDisplay` (`backtest_html.py:1059-1064`).

## Trade Chart Caliber
- On 2026-12-07 the trade-panel dividend chart was traced to `backtest_trade_signals.py:960-972`: `collect_trade_chart_tables` loops over `INDICES`, uses `dividend_panel(code)`, and calls `_maybe_add(..., price_col="total_return_close")` when `total_return_close` exists, with `buy_fn=is_buy_signal_row` and missing-column panels skipped.
- On 2026-12-04 cached 930955 price close was 11739.67 and H20955 total-return close was 23682.32; the screenshot chart value 23683.2 matched H20955 while intraday around 11927 matched the 930955 price index.
- Comparing backtest returns or market value (full return) directly with chart price points requires matching caliber; this trade-panel mismatch is full-return versus price-index caliber, while price-index chart paths can still have mismatches from intraday versus close or previous close.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "software_project",
  "name": "backtest_panel_logic",
  "source_extraction_id": "d5ca2fab094f44ceb2d2dae2544ec237",
  "version": 1,
  "memory_type": "entities"
}
-->