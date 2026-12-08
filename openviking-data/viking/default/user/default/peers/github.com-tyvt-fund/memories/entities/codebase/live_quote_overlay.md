# Live Quote Overlay
The fund repository has an existing live-quote overlay flow that applies realtime prices to signal snapshots, including the dividend report path confirmed on 2026-12-08.

## Realtime Fetch
- `realtime_quote.py:fetch_live_quotes(index_codes=None)` returns `{index_code: LiveQuote}` and returns `{}` when `offline_mode_enabled()` is true.
- It builds symbols from `TENCENT_SYMBOL_BY_INDEX` (or the given codes), GETs `TENCENT_QUOTE_URL` with two attempts, timeout 15, gbk decoding, and parses response lines with `_parse_quote_line`.
- `TENCENT_SYMBOL_BY_INDEX` maps `H30269` to `csH30269`, `000922` to `sh000922`, and `930955` to `cs930955`; `tencent_symbol_for_index` performs the lookup.

## Overlay Application
- `live_snapshot.py:apply_live_quote(snapshot, quote, params=None)` overwrites the panel's last close with `quote.price` and recomputes `pct_above_low`, `pct_below_high`, `year_range_position`, `ma_slope_pct`, `below_ma`, and window extrema.
- It sets `live_price`, `live_quote_time`, `close_prev`, `close`, and `live_price_delta_pct`; `resolve_live_price_params(index_code)` supplies the close column and lookback/MA parameters.
- `live_snapshot.py:maybe_apply_live(snapshot, live_quotes)` applies the matching quote; `format_live_meta_extra` renders live metadata and is used in `core.py`, `report.py`, `cn_broad_signal.py`, `cyb_signal.py`, and `us_index_signal.py`.

## Dividend And Amount Paths
- `report.py:generate_dividend_report(index_codes=None, live_quotes=None)` calls `generate_report(index_codes, live_quotes=live_quotes)`, so dividend reports do receive live quotes; `report.py` obtains them via `fetch_live_quotes()`.
- `core.py:build_index_section` calls `maybe_apply_live(buy_eval, live_quotes)` after `evaluate_buy_signal`, then refreshes `pe`, `dividend_yield`, and spread from the returned panel before dividend signal evaluation, and passes `quotes_attempted=live_quotes is not None` to `format_live_meta_extra`.
- `buy_amount_allocation.py:_fetch_one_index_state` also calls `maybe_apply_live`; `live_price_delta_pct` feeds `buy_amount_change.py` and `buy_amount_config.py` for buy-amount adjustment.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "codebase",
  "name": "live_quote_overlay",
  "source_extraction_id": "c38a7d76e3234e609793f720dc8fb300",
  "version": 1,
  "memory_type": "entities"
}
-->