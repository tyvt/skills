# free-stockdb
free-stockdb is a local quantitative data engine for A-share daily and minute K-line data and ETF minute data, integrating incremental sync, local cache, price adjustment, batch query, backtesting, and indicator calculation.

## Description
- GitHub repository: https://github.com/hello245m/free-stockdb; test release 0.3.5; README SHA 710db1c99692bb5aea959f77c7b564d2e7217545.
- Verified on 2026-12-07 from the official README fetched via GitHub API and base64-decoded to UTF-8.
- Supports daily, weekly, monthly, and 1/5/15/30-minute K-line plus tick data on demand.
- Fields include price, volume, turnover, valuation, market cap, and ST; supports forward, backward, no adjustment, and raw adjustment factors.
- Covers stocks, ETFs, industry and concept sectors with bidirectional lookup.

## Data Model
- It is a local data engine, not a data source, and does not produce market data itself.
- Data is fed by user-configured `sync_url.txt` sync nodes, intranet snapshots, `file://` offline sync, or local write interfaces.
- Data is stored locally with Zstd compression, avoiding remote API latency and concurrency quotas.
- The README's "5 indices" are technical indicators MA/MACD/KDJ, not securities index valuation.

## Limitations For Index Valuation
- No securities index valuation series, so no historical dividend yield or PE percentile for CNI indices 980081/980092.
- Valuation and market-cap fields are individual-stock caliber only.
- A configurable local service supports LAN collaboration and distributed backtests.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "software_project",
  "name": "free_stockdb",
  "source_extraction_id": "b5cbc549979d4fd7b3f217ddec689579",
  "version": 1,
  "memory_type": "entities"
}
-->