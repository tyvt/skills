# Index DCA Strategy
The index DCA strategy in D:\repository\fund generates buy/watch/sell signals from valuation percentiles, equity-bond spread, price position, and similar indicators, with local reports, scheduled WeChat pushes, and backtests; DCA means staged investment driven by valuation and price conditions, not fixed-date deductions.

## Project Scope and Entry Points
- Covers 5 indices: 2 broad-base, 1 ChiNext, and 2 US indices; the README table lists 000688 STAR 50, 399006 ChiNext, NDX Nasdaq-100, and SPX S&P 500.
- Requires Python 3.10+ and depends on pandas, akshare, requests, beautifulsoup4, curl_cffi, lxml, duckdb, and pyarrow.
- Main entry points: report.py for local reports, push.py for WeChat pushes, setup_task.bat for a weekday 14:00 scheduled task, and backtest_trade_signals.py for buy/sell backtests.
- WeChat pushes use ServerChan, with the key configured as SERVERCHAN_SENDKEY in push.env.

## Data Sources and Synchronization
- DATA_SOURCES.md holds the full data-source list; data_sources.py holds the URL registry, including China Securities, East Money, FRED, and Sina.
- sync_data_cache.py pulls six indices and valuation history into cache/, supports --check-local, and supports FUND_OFFLINE read-only local-cache mode.
- sync_market_duckdb.py handles DuckDB synchronization; scripts/validate_data_baostock.py cross-validates data sources including baostock, government bonds, ETFs, and US PE.
- US valuation index prices come from FRED plus akshare Sina US index data; 10-year US Treasury yields come from FRED DGS10 with akshare as backup.

## Valuation and Backtest Architecture
- PE/PB percentile windows are about 10 years, or 2520 trading days; the buy side uses a recent 252-trading-day price-position filter.
- US valuation uses Forward PE with PEG fallback logic: explicit configuration, implied growth, 5-year historical growth, then NDX 19% fallback.
- VectorBT vectorized backtests use a separate .venv-vectorbt, fixed vectorbt==0.28.5, and write results to output/vectorbt/.
- The local Parquet data lake merges StockDB daily K-line and valuation data with RQAlpha bundle metadata such as trading calendar, price limits, dividends, and splits, and does not rely on market.duckdb.

## Buy Thresholds
- Backtest HTML tooltips show US/NDX thresholds: trend fuse must be at least 5%, and the close must be at or below the buy cap before investing.
- ChiNext A-share thresholds: 5-year PEG must be <=2.0, tightened from 2.2 by commit 3f8251e observed on 2026-12-09; market PE percentile must be <=60; a near-30-day-low buy must be <=that low multiplied by 1.06, meaning no more than 6% above the low; drawdown add-on uses strict >20% -> 2x and >30% -> 3x; the valuation-extreme sell point was closed.

<!-- MEMORY_FIELDS
{
  "category": "程序",
  "name": "fund",
  "source_extraction_id": "e17b22a8d9f845d8b306d5cf106a1842",
  "peer_id": "github.com-tyvt-fund",
  "version": 3,
  "memory_type": "entities"
}
-->