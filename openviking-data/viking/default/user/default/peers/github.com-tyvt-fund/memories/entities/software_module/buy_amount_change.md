# Buy Amount Change
The buy-amount scaling code calculates daily-change multipliers and is wired through backtest, budget, and configuration resolvers.

## Formula
- `buy_amount_change.py:39` declares `sensitivity: float | None = None`; `:45` uses `amount = base * clamp(1 - sensitivity * daily_change, min, max)`.
- `:46` gives an example with `sensitivity=10`: a 3% drop becomes `1.30×` and a 3% rise becomes `0.70×`.
- `:51` uses `BUY_AMOUNT_CHANGE_SENSITIVITY`; `:54` sets `sens = BUY_AMOUNT_CHANGE_SENSITIVITY if sensitivity is None else sensitivity`.

## Resolvers
- `buy_amount_change.py:63` defines `resolve_change_scaled_amount(...)`; `:68` accepts `index_code=None`; `:77` multiplies by `drawdown_amount_multiplier(row_field(row, "pct_below_high"), index_code)`.
- `buy_amount_change.py:81` defines `make_change_amount_fn(...)`; `:88` accepts `index_code=None`; `:118` also multiplies by `drawdown_amount_multiplier(row_field(row, "pct_below_high"), index_code)`.
- `buy_amount_change.py:124` defines `format_change_amount_line(snapshot, base: float, index_code=None) -> str`; `:131` computes `amt = resolve_change_scaled_amount(base, snapshot, index_code=index_code)`.

## Config and Budget
- `buy_amount_config.py:1` describes buy amounts as base config, change scaling, and report display; `:8` imports `resolve_change_scaled_amount`.
- `buy_amount_config.py:23` defines `_change_scale_enabled(amounts)`; `:26` checks `amounts is not None and "change_scale" in amounts`, and `:27` returns `bool(amounts.get("change_scale"))`.
- `buy_amount_config.py:31` defines `resolve_simulate_amount`; `:63` bypasses scaling when `_change_scale_enabled(amounts)` is false; `:65` returns `make_change_amount_fn`.
- `buy_amount_budget.py:1` describes remaining budget, estimated annual investment, and change scaling; `:141-142` read `amounts.get("change_scale", BUY_AMOUNT_CHANGE_SCALE_ENABLED)`, `:148` checks `change_scale and panel is not None and not panel.empty`, and `:163` handles `if not change_scale`.
- `backtest_trade_signals.py:1353` exposes `--no-tier` to disable change scaling and use the fixed base single-buy amount; `:1367` sets `tier_enabled = not args.no_tier`.

## Backtest Amounts
- `backtest_buy_signals.py:686` describes single-index amount parsing as fixed or change-scaled; `:697` and `:724` call `resolve_simulate_amount`; `backtest_trade_signals.py:505` also returns `resolve_simulate_amount(...)` and `:1133` reads `amounts.get("change_scale")`.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "software_module",
  "name": "buy_amount_change",
  "source_extraction_id": "f149cda2ea534446b64ba47855221454",
  "version": 1,
  "memory_type": "entities"
}
-->