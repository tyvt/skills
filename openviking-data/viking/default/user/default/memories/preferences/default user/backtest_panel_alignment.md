- Requires backtest and live-decision HTML panels to align their displayed criteria strictly with production gates and add-position logic, preferably generated from the same config/data source to avoid stale display distorting validation.
- Only reads HTML results; considers testing wasted if the panel displays incorrectly, even when production logic is correct.

<!-- MEMORY_FIELDS
{
  "user": "Default User",
  "topic": "backtest_panel_alignment",
  "source_extraction_id": "cb74885b1c5e476ab4eec1916722b864",
  "version": 1,
  "memory_type": "preferences"
}
-->