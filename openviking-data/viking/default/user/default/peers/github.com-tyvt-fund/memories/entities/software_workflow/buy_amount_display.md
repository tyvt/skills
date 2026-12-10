# Buy Amount Display（记录）


# Buy Amount Display
The buy-amount display path formats live report amounts, enriches signals, and exports advice-card amounts.

## Live Report Formatting
- `buy_amount_config.py:70-90` defines `format_live_buy_amount_line(snapshot, base, index_code=None)` and imports `BUY_AMOUNT_CHANGE_SCALE_ENABLED` and `format_index_price`; when global scaling is enabled it delegates to `format_change_amount_line`, otherwise it formats current close, previous close, and delta when available, then `**base元**`.
- `buy_amount_config.py:93-138` defines `enrich_signal_buy_amount(index_code, snapshot, signal_eval)` to add buy amounts to report display only when `is_buy` is true; it imports `BUY_AMOUNT_CHANGE_SCALE_ENABLED`, `get_buy_amount_base`, and `is_index_recommended`.
- It computes `recommended = is_index_recommended(index_code)`, `base = get_buy_amount_base(index_code)`, `mult = cooldown_amount_multiplier or 1.0`, and `effective_base = base * mult`; it sets `recommended`, `buy_amount_base`, `buy_amount_effective`, and returns early when `base <= 0`.
- With scaling enabled, lines 119-128 call `resolve_change_scaled_amount(effective_base, snapshot, index_code)`, set `buy_amount`, set `daily_change_pct`, and build `buy_amount_line` via `format_change_amount_line`; line 117 adds a frequency-compensation hint only when `mult > 1.01`.
- Without scaling, lines 129-137 set `buy_amount = effective_base` and build `buy_amount_line` from live-price formatting or a plain `**effective_base 元**` message.

## Advice Export
- `export_advice_sqlite.py:9` says frontend recomputes amounts and signals with config thresholds and aligns with `change_multiplier` and evaluators; `:11` says it reads the existing Python pipeline `report.generate_reports + build_advice_by_code` and introduces no new data source.
- `export_advice_sqlite.py:144-150` reuses the processing loop to produce `by_code + cfg`, skips a second full backtest when sections are supplied, imports `build_advice_by_code`, and calls `advice = build_advice_by_code(sections)`.
- `export_advice_sqlite.py:169` writes fields into `by_code[code]`; `:182` returns `by_code, _config_payload()`.

## HTML Advice Amount
- `backtest_html.py:177-187` defines `_advice_change_and_amount(section)` to parse real-time change percent from report text with `_REALTIME_CHANGE_RE`; `change_pct = float(match.group(1))/100` when present.
- Its docstring describes a base 50 yuan × "buy more as it falls" multiplier; it imports `change_multiplier` from `buy_amount_change` and `BUY_AMOUNT_DEFAULT` from `config`, then computes `mult = change_multiplier(change_pct)` and `amount = round(BUY_AMOUNT_DEFAULT * mult)`.
- `backtest_html.py:190` defines `render_daily_advice_block`, the block associated with the advice amount calculation.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "software_workflow",
  "name": "buy_amount_display",
  "source_extraction_id": "f149cda2ea534446b64ba47855221454",
  "version": 1,
  "memory_type": "entities"
}
-->