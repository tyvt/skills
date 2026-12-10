# daily advice pipeline（实体记录）
Pipeline that refreshes and computes the daily advice displayed in trade_inception_present.html.

## Refresh Flow
- `push.py` → `refresh_daily_advice` → `report.generate_reports` first calls `fetch_live_quotes()`, then applies `maybe_apply_live` to each index snapshot before computing buy/sell conditions.
- With a live source, conditions are recomputed from live data; without one, the pipeline falls back to the latest close, so cards may show "当日涨跌 —" or a multiplier around 1.0.
- Report change text such as `实时 … +x%` is parsed for daily-change information.
- Generation can parse `format_live_meta_extra`'s `实时 价位 ±% 时间` in `backtest_html.render_daily_advice_block` to add price display, or add a `live_price` field to sections instead of relying on regex.
- Static HTML cannot keep updating after the page opens; continuous refresh needs front-end polling of a quote API or shorter scheduled `push.py` runs.

## Chart and Linking
- The lower K-line/line chart still uses backtest-written `ALL_DATA` and does not follow intraday quotes.
- Index-linked display can be implemented by generating only the selected index or adding JS to `indexSelect` that uses `data-code` to hide unselected cards.

## Nontrading Implementation
- Nontrading support moved `code/data` lookup before the trading-time check and adjusted the nontrading branch so price and signal stay synchronized.

<!-- MEMORY_FIELDS
{
  "category": "project_pipeline",
  "name": "daily_advice_pipeline",
  "source_extraction_id": "620985e91c96493da70874475b933199",
  "version": 1,
  "memory_type": "entities"
}
-->