# CN Broad Sell Logic（记录）
The CN broad sell logic in the fund repository routes valuation take-profit checks through configurable sell-extreme trackers and the shared backtest simulation path.

## Sell Dispatch
- `cn_broad_signal.py` `cn_broad_valuation_sell_fn(index_code, snapshot)` returns `{"is_sell", "fraction", "reason"}`; it returns no sell when `sell_extreme_enabled` is false and otherwise calls `_cn_broad_extreme_tracker(index_code, cfg)` with `{"code": index_code}` merged into the snapshot.
- `evaluate_cn_broad_sell(snapshot)` uses the tracker when `sell_extreme_enabled` is true, with default reason "自身PE分位+浮盈分层止盈" and criterion "分层止盈卖出"; when no sell it reports "估值/浮盈未达分层止盈".
- `backtest_trade_signals.py` assigns `cyb_valuation_sell_fn` for `CYB_INDEX["code"]` when `CYB_SELL_ENABLED`, otherwise assigns `cn_broad_valuation_sell_fn` for codes where `cn_broad_sell_enabled(code)` is true.
- With `has_sell` and `trailing_cfg`, simulation uses `simulate_trades_trailing(... valuation_sell_fn=...)`; otherwise it uses `simulate_trades(...)`.

## Panel Inputs and Caching
- `_cn_broad_row_snapshot(row, index_code)` exposes `code`, `pe_percentile`, `pb_percentile`, `dividend_percentile`, `spread_percentile`, `market_pe_percentile`, `pct_above_low`, `pct_below_high`, `year_range_position`, and `ma_slope_pct` to signal evaluators.
- `_cached_signal_pair(eval_pair_fn)` caches buy/sell results by `_dt` or `date`, so the same trading day is evaluated once for both `buy_fn` and `sell_fn`.
- The current architecture treats `market_pe_percentile` as 中证全指 market PE and `pe_percentile` as the index's own PE; `market_pe_percentile` is used for buy gating while `ExtremeSellTracker` sells on self PE percentile.

## Thresholds
- `config/cn_broad.py` maps per-index config keys to `CN_BROAD_{code}_*` environment suffixes, including `sell_extreme_enabled`, `sell_extreme_pe_split_pct`, `sell_extreme_pe_clear_pct`, `sell_extreme_gain_min_pct`, `sell_extreme_trail_drawdown_pct`, and `buy_market_pe_pct_max`.
- Default CN broad sell thresholds include `sell_extreme_enabled=True`, `sell_extreme_pe_split_pct=85.0`, `sell_extreme_pe_clear_pct=95.0`, `sell_extreme_gain_min_pct=0.50`, `sell_extreme_trail_drawdown_pct=0.15`, `sell_trailing_min_hold_days=90`, and `sell_cost_lookback_days=252`.
- For `000688` STAR 50, overrides include `buy_market_pe_pct_max=50.0`, `percentile_min_days=250`, `buy_spread_percentile_min=64`, `buy_max_year_range_pct=0.38`, `sell_trailing_drawdown_pct=0.125`, and `sell_min_unrealized_gain_pct=0.50`.
- A config comment says `000688` selling was positive in sensitivity testing (5 valid endpoints, only 1 where "not selling" was better), so `sell_extreme_enabled` should remain enabled; divergence with `399006` is handled by the whitelist in `config/backtest_risk.py:10`.

## Sensitivity Context
- On 2026-12-07, exploration targeted a new CN broad sell trigger based on market PE and/or self PE plus a threshold sweep; untracked ablation scripts in the working tree included `scripts/ablation_b_gate.py`, `scripts/ablation_cyb_dual.py`, `scripts/ablation_cyb_monthly_take_profit.py`, `scripts/ablation_cyb_sell_sensitivity.py`, and `scripts/ablation_price_gate.py`.
- `config/env.py` loads `CONFIG_FILE` (`push.env`) into `os.environ` without overwriting existing variables; `_env_float_any` and `_env_int_any` read ordered names, enabling threshold overrides for sweeps.
- `backtest_trade_signals.py` `main()` accepts `--ranking`, `--no-tier`, `--no-html`, and `--amount`, and writes `trade_inception_present.md` plus optional HTML with `format_backtest_amount_note(amounts)` as the subtitle.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "signal_logic",
  "name": "cn_broad_sell",
  "source_extraction_id": "05e028802ccf48278cc688c650096073",
  "version": 1,
  "memory_type": "entities"
}
-->