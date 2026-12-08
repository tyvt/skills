# Live Quote Overlay
The live-quote overlay supplies one current price and updates selected indicators, but it cannot rebuild frontend signals by itself.

## Quote Fetching
- `realtime_quote.py` fetches free realtime quotes from Tencent Finance with no API key via `TENCENT_QUOTE_URL` and returns `{}` offline.
- `LiveQuote` fields are `index_code`, `symbol`, `price`, `prev_close`, and `quote_time`.
- Realtime quotes cover H30269, 000922, 930955, 000688, 399006, NDX, and SPX.

## Snapshot Overlay
- `live_snapshot.py` overlays live prices onto the daily snapshot through `maybe_apply_live`/`apply_live_quote`.
- It recomputes price-position indicators such as `ma_slope_pct`, `below_ma`, and lookback/range extrema.
- `generate_reports` calls `fetch_live_quotes()`; `maybe_apply_live()` recomputes price-position conditions at `report.py:166` and `live_snapshot.py:101`; `core.py:265` applies live quotes to dividend buy evaluation.

## Frontend Limits
- The overlay has only one live price and the previous close, without a live historical series.
- It does not recalculate percentiles, moving averages, or near-low conditions, and buy/sell/hold signals cannot be rebuilt from the frontend alone.
- The 00:00 job has no live quotes and falls back to the previous close.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "code_module",
  "name": "live_quote_overlay",
  "source_extraction_id": "54a512b53e8b4877933a468176d71384",
  "version": 1,
  "memory_type": "entities"
}
-->