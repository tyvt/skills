# Trade panel index inclusion（记录）
trade_inception_present.html sources its index dropdown, charts, and advice cards from generated data, so adding an index needs configuration plus a backtest rerun rather than generation-logic edits.

## Inclusion mechanism
- Dropdown and chart data come from INDICES via collect_trade_chart_tables in backtest_html.py.
- Daily advice cards come from push.refresh_panel through DAILY_ADVICE_BY_CODE.
- Adding an index therefore needs config changes and a full backtest rerun (for example, python backtest.py --mode trade --start 2015-01-01), not edits to generation logic.

## Example
- On 2026-12-02, 中证红利 (000922) was added this way and verified present in the footer meta, dropdown, advice card, ALL_DATA, and backtest table of the regenerated HTML.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "technical_pattern",
  "name": "panel_index_inclusion",
  "source_extraction_id": "cd843256bfca49d983b52763c04bd35b",
  "version": 1,
  "memory_type": "entities"
}
-->