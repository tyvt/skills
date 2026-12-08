# advice_engine.js
advice_engine.js is the frontend advice engine in `D:\repository\fund\web\advice_engine.js` used by generated backtest HTML to render advice cards and tooltip lines.

## Tooltip Constraints
- `recomputeCondition` at L48 depends on `export_advice_sqlite.py::_recompute_meta`, which uses a fixed baseline date; the frontend cannot recompute historical-day metrics from historical prices, so Python must pre-generate `ADVICE_BY_DATE`.
- PEG and percentile items without `recompute` echo detail as-is.
- Do not call data sources outside AdviceEngine; `DAILY_ADVICE_BY_CODE` being undefined is a fact.

## Related Export
- `export_advice_sqlite.py` has `_recompute_meta` at L103, sets `entry["recompute"]` at L167, and defines `build_inline_payload` at L185.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "code_file",
  "name": "advice_engine_js",
  "source_extraction_id": "d617b639fad84382a516af21d0e9c9c4",
  "version": 1,
  "memory_type": "entities"
}
-->