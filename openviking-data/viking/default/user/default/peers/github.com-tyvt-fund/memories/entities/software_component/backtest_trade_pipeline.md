# backtest trade pipeline
The backtest trade pipeline in the fund repository evaluates signals, applies sell and cooldown rules, and computes backtest metrics.

## Unified Sell and Caching
- `backtest_trade_signals.py:147-153` describes an A-scheme single coarse trailing take-profit: three indices use one rule (unrealized gain >=50%, drawdown from peak >=15%, hold >=90 days); the old valuation-stage / spread / MA200 / PEG / TTM-PE sell logic was deleted from this path, leaving `_UNIFIED_SELL_TRAILING = {"trailing_drawdown_pct": 0.15, "min_unrealized_gain_pct": 0.50, "min_hold_days": 90}`.
- `_cyb_trailing_cfg()` returns `None` unless `CYB_SELL_ENABLED`, otherwise `dict(_UNIFIED_SELL_TRAILING)`; `_cn_broad_trailing_cfg(code)` returns `None` unless `cn_broad_sell_enabled(code)`, otherwise the same dict; `_us_trailing_cfg(key)` returns `None` unless `us_index_sell_enabled(key)`, and for `spx` it sets `min_gain = 0.0` before returning the unified dict.
- `_cached_signal_pair(eval_pair_fn)` uses a local `cache = {}` keyed by `_signal_cache_key(row)`, not `lru_cache`, so a same-day buy/sell signal pair is evaluated once and returned as the buy and sell lambdas.
- `_cooldown_buy_fn(panel, buy_fn, index_code, start_date, end_date=None, date_col="date", price_col="close")` applies buy-signal cooldown with big-drop release through `buy_cooldown.apply_cooldown_to_mask`, maps allowed `_dt` values to `YYYY-MM-DD` dates, and returns the original `buy_fn` when disabled or when the sample is empty.

## Signal Paths
- `_cyb_signals(row)` builds an `evaluate_cyb_signal` snapshot with `pe`, `pb`, `pe_percentile`, `pb_percentile`, `market_pe_percentile`, `pct_above_low`, `pct_below_high`, `year_range_position`, `ma_slope_pct`, `below_ma`, `historical_growth`, `close`, `recent_signal_buy_avg`, `peak_since_last_buy`, and `days_since_last_buy`, then returns `ev["is_buy"]` and `ev.get("is_sell", False)`; `_cyb_signal_fns()` returns `_cached_signal_pair(_cyb_signals)`.
- `backtest_trade_signals.py` imports `get_cn_broad_signal_config` and `evaluate_cyb_signal` from `cyb_signal`; `backtest_all` prepares the CYB panel/code/amount, obtains `cyb_buy` and `cyb_sell` from `_cyb_signal_fns()`, passes `trailing_cfg=_cyb_trailing_cfg()`, and has a separate `_cyb_sell_dates` path around lines 995-1006.
- `backtest_trade_signals.py:1072` uses `get_cn_broad_signal_config(item["code"])` in the CN broad path.

## Metrics and Amounts
- `backtest_metrics.py` defines `CapitalTracker`, XIRR annualization via `xirr_annual_pct` and `xirr_pct`, `max_drawdown_pct(nav)`, and metric builders that accept `deployed_daily`, `investor_cashflows`, `terminal_value`, `trading_days`, `profit`, `total_bought`, daily returns, risk-free rate, periods per year, total return, and optional sell flows.
- `backtest_trade_signals.py:561,574`, `buy_amount_ranking.py:129`, and `backtest_break_even.py:151` set `valuation_price_col="total_return_close"` for backtest return-caliber configuration.
- Buy-amount config sets `DIVIDEND_BUY_AMOUNT=100`, `CN_BROAD_BUY_AMOUNT=50`, `BACKTEST_OTHER_BUY_AMOUNT=50`, and per-code bases for `NDX`, `SPX`, `399006`, `000688`, `H30269`, `000922`, and `930955` using `BUY_AMOUNT_DEFAULT=50`.
- `REMAINING_INVESTMENT_BUDGET`/`ANNUAL_INVESTMENT_BUDGET` default to 50,000, `ANNUAL_INVESTMENT_TARGET=0`, `BUY_AMOUNT_REFERENCE_ANNUAL_BUDGET=72,577`, `ANNUAL_INVESTMENT_BUDGET_BY_YEAR` is generated, and annual budget is disabled; scaling uses `base * clamp(1 - sensitivity * daily_change_pct, min_mult, max_mult)` with sensitivity 10 and multiplier 0.5-2.0, `BUY_AMOUNT_RETURN_MAX=True`, and position allocation/ranking disabled.

## CLI and Validation
- `backtest.py` dispatches by `--mode` with default `trade`; `trade` runs `backtest_trade_signals` and targets `trade_inception_present.md/html`, `inception` is equivalent to `trade`, and `break-even` maps to `backtest_break_even` for break-even extreme testing (DCA only, daily tracking of principal and market value).
- After a successful backtest it auto-refreshes the current-day advice panel via `push.refresh_panel()` and prints the path while failures only warn; related test command is `PYTHONPATH=. python -m pytest tests/test_backtest_html.py -q`, and artifact rebuild uses `backtest.py -m trade`.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "software_component",
  "name": "backtest_trade_pipeline",
  "source_extraction_id": "146647d4caf24f658cc6d4fca3c24572",
  "version": 1,
  "memory_type": "entities"
}
-->