# Fund Drawdown Add-on
The fund drawdown add-on rules define when double-innovation indices receive larger buy multiples and how dividend indices are excluded.

## Multiplier Rules
- `valuation_trend_sell.py:drawdown_amount_multiplier(pct_below_high, index_code=None)` returns 1.0 for dividend indices `H30269`, `000922`, and `930955`, and for missing or invalid drawdown.
- It gives `399006` and `000688` strict ladders `>20%` -> 2x and `>30%` -> 3x; other indices or `index_code=None` keep legacy `>=25%`/`>=35%` ladders for compatibility.
- `tests/test_valuation_trend_sell.py` records the double-innovation strict ladder and states dividend indices have had the add-on removed, with buy multiplier always 1x at any drawdown depth.
- `backtest_break_even.py` daily strategy uses equal-weight `budget / n` per period; drawdown add-on investing was removed and totals are normalized to `budget`.
- `tests/test_addon_removed.py` and `tests/test_dividend_b_gate.py` assert the removed dividend add-on in export/backtest and that dividend B-mode panels contain no `回撤加码` item.

## Display And Configuration
- `cn_broad_signal.py` and `cyb_signal.py` append a display-only `回撤加码` criterion for `399006`/`000688` after scoring, with current drawdown, strict ladder detail, `show_if_buy=True`, and `mark_passed=_dd_mult > 1`; it does not affect `need`, `base_buy`, or `is_buy`.
- `signal_format.py:215-218` skips criteria whose `show_if_buy` is true when `signal_eval.is_buy` is false before collecting `display_rows`.
- `config/__init__.py` wildcard-imports `config.dividend`; `DIVIDEND_B_GATE_INDEX_CODES` is ("H30269", "000922", "930955").
- `config/buy_amount.py` calls `get_addon_ladder("399006")` for the double-innovation ladder.
- `export_advice_sqlite.py` sends the double-innovation ladder to the frontend for consistent real-time amount recalculation; `建议倍数` is only for double-innovation indices `399006`/`000688`, not dividend or US indices.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "financial_rule",
  "name": "fund_drawdown_addon",
  "source_extraction_id": "5041107f8a6541a483f48814d65cbed4",
  "version": 1,
  "memory_type": "entities"
}
-->