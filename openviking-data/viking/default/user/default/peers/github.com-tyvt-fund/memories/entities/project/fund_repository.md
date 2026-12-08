# fund repository
The fund repository at D:\repository\fund is the workspace for the dividend B-gate backtest ablation and price-position experiments.

## Gate And Price Position
- dividend_data.py:240-252 implements the current B gate with spread quantile and PE quantile only; price position is skipped by an early return.
- price_position.py:96 defines pct_below_high as 1 - close / high_n, a 0-1 decimal where larger values mean farther from the 252-day high; price_position.py:256 defines pct_below_high_for_simulated_close.
- sell_trailing.py:8 defines row_field(row, name, default=None).

## Backtest Integration
- backtest_trade_signals.py:40 imports is_buy_signal_row.
- backtest_trade_signals.py:533 and 965 create buy_fn lambdas calling is_buy_signal_row(r, c).
- The second-round approach patches is_buy_signal_row in an independent worker before importing the backtest module, implementing original B-gate logic AND pct_below_high >= floor without production-code changes.

## Artifacts
- output\ablation\b_gate_ablation.md holds the B-gate dual-indicator ablation results.
- scripts\ablation_b_gate.py is the ablation script, and D:\plan\fund\20261207-1722-price-position-ablation.md is the second-round price-position ablation plan.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "project",
  "name": "fund_repository",
  "source_extraction_id": "aab16300e1e7453baad4827e73676807",
  "version": 1,
  "memory_type": "entities"
}
-->