# Tooltip Duplicate Drawdown Multiplier（记录）
On 2026-12-09, the user (github.com-tyvt-fund) flagged that the CYB/KC50 buy-advice tooltip shows the drawdown add-on multiplier twice (both 2倍 in the 2026-09-17 example), and the assistant pinpointed the two generation sites.

## Duplication Detail
- The 回撤加码 condition detail ends with `当前 {_dd_mult:g}倍` (e.g., `当前回撤 24.6%；>20%→2倍、>30%→3倍（严格大于）；当前 2倍`), generated at `cyb_signal.py:228-235`.
- `backtest_html.py:1193` appends a separate `倍投  {am}倍` line from `card.addonMult` when am > 1 for codes 399006/000688.
- `build_advice_by_code` extracts `addonMult` from that same 回撤加码 detail via regex `当前\s*([0-9]+(?:\.[0-9]+)?)\s*倍` at `backtest_html.py:524-532` (only codes 399006/000688, only when >1).
- The user clarified the two texts are not literally identical (`当前 2倍` vs `倍投  2倍`) but carry the same value, so the multiplier value is duplicated in the tooltip.
- The add-on is display-only: `cyb_signal.py:218` notes it does not affect scoring or buy decisions; the ladder (>20%→2倍, >30%→3倍, strictly greater) also appears in `config/buy_amount.py:235`.

## Status
- No code change was applied; this was investigation only as of 2026-12-09.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "technical_pattern",
  "name": "tooltip_duplicate_multiplier",
  "source_extraction_id": "a70b9e7c849e409086d4e9b3739ff532",
  "version": 1,
  "memory_type": "entities"
}
-->