# Daily Advice Panel
The daily advice panel is a generated HTML section in the `D:\repository\fund` backtest workflow for current buy/sell advice.
## Advice Payload
- `build_advice_by_code()` builds a by-code dict containing code, name, title, signal, signalClass, changePct, mult, amount, reason, priceDisplay, conditions, and tencentSymbol.
- `_advice_change_and_amount()` parses the realtime percentage and computes the amount as `round(BUY_AMOUNT_DEFAULT * mult)` using `change_multiplier()`.
- `render_daily_advice_block()` embeds `window.__ADVICE_INLINE__`, an `advice-card-host`, a live price line, and start/end markers.
## Refresh Path
- `push.py` refreshes the panel through `refresh_panel()`, which calls `backtest_html.refresh_daily_advice()` on `PANEL_PATH`.
- `refresh_daily_advice()` rewrites only the `DAILY_ADVICE_START`/`DAILY_ADVICE_END` block and preserves chart data using an atomic write.
- `PANEL_PATH` is `BACKTEST_OUTPUT_DIR / f"{BACKTEST_TRADE_PRESENT_LABEL}.html"`.
## Parsing
- `_parse_conditions(text)` parses section lines formatted as `✓/✗ name: detail` and sets `passed` when the mark is `✓`.
- It splits names and details on either `:` or `：`, adds a tip for the `趋势熔断` condition, and is called from `build_advice_by_code()`.
- A parser test exists in `tests\test_backtest_html.py`.
## Validation
- `refresh_panel()` checks for the start/end markers, an advice card or `advice-card-host`, and absence of the `生成失败` generation-failure marker.
- It raises `RuntimeError` when the panel lacks a valid advice card or reports generation failure.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "software_feature",
  "name": "daily_advice_panel",
  "source_extraction_id": "6a4197d890d7412db9e4510699d4a254",
  "version": 1,
  "memory_type": "entities"
}
-->