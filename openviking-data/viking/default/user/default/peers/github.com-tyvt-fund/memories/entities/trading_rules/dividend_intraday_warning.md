# Dividend Intraday Warning（记录）
The dividend B-gate intraday warning is a core.py feature that shows a reference-only intraday signal while keeping daily-close judgment authoritative.

## Judgment Logic
- `build_intraday_warning(buy_eval, gate)` implements the dividend B-gate intraday warning; its docstring says judgment stays based on daily close and the intraday result is reference only.
- Spread percentile and PE percentile use T-1 daily values; price drawdown uses the real-time inferred `pct_below_high_live`, and `live_close` is copied into `close` when present.
- The result contains rows, conclusion, note, and `price_live` (the float price drawdown when valid).
- The conclusion is "盘中三项同时满足，仍需收盘确认后执行" when all three checks pass and "盘中价格回撤未达标: {price_text}" when price drawdown fails; the note states intraday satisfaction may fall back at close and daily close is authoritative.

## Helpers And Integration
- `drop_intraday_price_row(text, intraday_warning)` removes the duplicate intraday price row from text.
- `format_intraday_warning(intraday_warning) -> list[str]` renders the conclusion and note as text lines.
- `build_index_section` calls `format_intraday_warning(signal_eval.get("intraday_warning"))` after `append_signal_block` and stores `section["intraday_warning"]`.
- Intraday warning text lines are conclusions/notes without ✓/✗ marks, so the panel condition parser discards them; the structured field is passed separately to card rendering.

## Tests
- `tests/test_intraday_warning.py` includes `test_conclusion_only_carries_live_price_row`, verifying the conclusion carries only the intraday-unique price drawdown because spread/PE are T-1 daily values already shown in close entries.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "trading_rules",
  "name": "dividend_intraday_warning",
  "source_extraction_id": "59c7afd0336645f4aba2d06d86de1d88",
  "version": 1,
  "memory_type": "entities"
}
-->