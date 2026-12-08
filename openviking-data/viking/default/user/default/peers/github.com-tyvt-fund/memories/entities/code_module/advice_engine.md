# Advice Engine
The frontend recommendation engine in the fund repository that recomputes buy advice from inline baseline data and live Tencent quotes.

## Architecture
- Python `export_advice_sqlite.py` `build_inline_payload()` emits `generated_at`, `schema_version`, `basis`, and `config`.
- `backtest_html.py` `render_daily_advice_block()` injects the payload as `window.__ADVICE_INLINE__={data_json}` into generated HTML.
- `web/advice_engine.js` `loadDb()` consumes `inline.basis` and `inline.config`; both are required or it reports missing inline data.
- The implementation uses `basis` for the payload; documentation referring to `byCode` is inaccurate, so the code is authoritative.

## Data Model
- `basis` is keyed by index code; each entry has `code`, `name`, `title`, `tencentSymbol`, `signal`, `signalClass`, `reason`, `priceDisplay`, `baseClose`, `conditions`, and `intraday`.
- Each condition may include a `recompute` object with `kind` of `low`, `high`, `range`, `trend`, or `trend_aux`, plus lookback and price/threshold values.
- Condition `detail` strings use a `买入需≤X` format, and the frontend extracts the ceiling price from that marker.

## Recompute Behavior
- Live prices come from `https://qt.gtimg.cn/q=` via JSONP; A-share timestamps are 14-digit `YYYYMMDDHHMMSS` strings normalized to readable form.
- Buy amount uses a percentage-change multiplier clamped by config min/max, with fallback base amount 50 and minimum amount 10.
- U.S. indices `NDX` and `SPX` flip their signal via the `趋势熔断` condition under live prices.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "code_module",
  "name": "advice_engine",
  "source_extraction_id": "875f99afc18d40fea57e67f73aa27ab8",
  "version": 1,
  "memory_type": "entities"
}
-->