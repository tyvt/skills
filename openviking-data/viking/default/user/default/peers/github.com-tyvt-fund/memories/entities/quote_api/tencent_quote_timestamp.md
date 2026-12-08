# Tencent Quote Timestamp Format
Tencent real-time quote API returns index timestamps in two formats depending on market.

## Format By Market
- A-share indices (cs930955, csH30269, sh000688, sh000922, sz399006) return `fields[30]` as a 14-digit compact string such as `20261207140453`.
- US indices (usINX, usNDX) return `fields[30]` as a 19-character readable string such as `2026-12-04 16:45:25`.

## Backtest Implementation
- `backtest_html.py` lines 1034-1037 convert the 14-digit form to `YYYY-MM-DD HH:MM:SS` with a regex and leave the readable form unchanged.
- The conversion logic was introduced in commit `2072715` (feat(backtest): 5s live refresh during trading hours only) by ty on 2026-12-04.
- The advice card live row renders the timestamp in `YYYY-MM-DD HH:MM:SS` format, for example `2026-12-04 17:15:59`.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "quote_api",
  "name": "tencent_quote_timestamp",
  "source_extraction_id": "7dfd526c42e444a3af44e89fd4c9bde5",
  "version": 1,
  "memory_type": "entities"
}
-->