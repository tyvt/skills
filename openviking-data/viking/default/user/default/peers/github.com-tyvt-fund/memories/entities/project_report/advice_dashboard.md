# Advice Dashboard
A generated HTML report in the fund repository for reviewing index backtests and daily advice cards.

## Artifacts
- Generated HTML: `D:\repository\fund\output\backtest\trade_inception_present.html`.
- Markdown backtest report: `D:\repository\fund\output\backtest\trade_inception_present.md`.
- Advice history SQLite export: `D:\repository\fund\output\backtest\advice_history.sqlite` with 7 indices.
- The generated page loads `vendor/sql-wasm.js` and `advice_engine.js` from the output directory.

## Index Coverage
- Tracked indices are Zhongcai Dividend Low Volatility (H30269), Zhongcai Dividend (000922), Dividend Low Volatility 100 (930955), STAR 50 (000688), ChiNext Index (399006), Nasdaq-100 (NDX), and S&P 500 (SPX).
- The 2026-12-04 backtest used a fixed baseline amount with change scaling, sensitivity 10, range 0.5–2×, and baseline 50 per index.

## Engine Behavior
- During export, `web/advice_engine.js` is copied to `output/backtest/advice_engine.js`.
- For NDX and SPX, the trend circuit-breaker condition determines whether the card signal is buy or watch from the live price.
- For other indices, all passing static and recomputed conditions produce a buy signal; failed recomputed conditions produce watch; otherwise the original static signal is retained.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "project_report",
  "name": "advice_dashboard",
  "source_extraction_id": "5e190dff9475435e951eaa41bc0c6860",
  "version": 1,
  "memory_type": "entities"
}
-->