# Price Gate Ablation Tooling
The fund repository includes a worker-based ablation script that tests adding a drawdown floor to the dividend B-gate buy judgment without changing production code.

## Ablation Script
- `scripts/ablation_price_gate.py` monkey-patches `dividend_data.is_buy_signal_row` inside a worker subprocess before importing backtest modules; env overrides apply only in-process and production code is unchanged.
- The patched judgment is the original B judgment AND `pct_below_high >= floor` (drawdown from the 252-day high at least floor), with an assertion after patching to confirm the patch landed.
- `floor <= 0` is the control group, fully equivalent to the original B judgment including NaN rows; otherwise `pct = row_field(row, "pct_below_high")` is read, None/NaN returns False, and `float(pct) >= floor` decides.
- Usage example `python scripts/ablation_price_gate.py --worker --floor 0.05 --out /tmp/x.json`; CLI flags include `--floor` (default 0.0), `--start`, `--end`, `--out`, and `--quick`.
- Quick mode runs floors `[0.0, 0.08, 0.15]` while full mode uses `PRICE_FLOORS`; the report columns are price-gate floor, index, buy count, max drawdown, XIRR, annualized return, and triggered-vs-nontriggered 20-day return gap.

## Buy-Signal Row Contract
- `dividend_data.py:347-361` defines `is_buy_signal_row(row, index_code)` and forwards `pct_above_low`, `pct_below_high`, `year_range_position`, `pe`, and `div_yield_spike` from the panel row into `is_buy_signal`.
- `dividend_data.py:224` begins `is_buy_signal` with leading parameters `spread`, `spread_percentile`, and `pe_percentile`.
- Production backtests call it at `backtest_trade_signals.py:533` and `:965` via `buy_fn = lambda r, c=code: is_buy_signal_row(r, c)`.
- A 2026-12-07 grep found 99 `pct_below_high` matches across `backtest_buy_signals.py`, `cn_broad_data.py`, `cn_broad_signal.py`, `us_index_data.py`, `us_index_signal.py`, `signal_scoring.py`, `buy_amount_change.py`, `valuation_trend_sell.py`, and `price_position.py`.

## Price-Position Helpers
- `price_position.py:90` defines `attach_pct_below_high(panel, lookback_days=252, close_col="close")`, adding `pct_below_high` (1 minus close divided by rolling high) and `lookback_high_price`.
- `price_position.py:169` defines `drawdown_from_high_ok(pct_below_high, min_drawdown_pct)`, returning `pct_below_high >= min_drawdown_pct` and treating None/NaN as not passing.
- `price_position.py:256` defines `pct_below_high_for_simulated_close`; around lines 314-335 it computes `dd_ok`, formats a percentage detail against the required threshold, and sets `applicable` only for non-null values.
- `signal_scoring.py:84-87` reads `pct_below_high` from the snapshot and adds `_clamp(float(pct_below_high) / 0.40 * 100)` to the score.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "codebase",
  "name": "price_gate_ablation",
  "source_extraction_id": "cd9c5321d4a543b2b51594acdcac886f",
  "version": 1,
  "memory_type": "entities"
}
-->