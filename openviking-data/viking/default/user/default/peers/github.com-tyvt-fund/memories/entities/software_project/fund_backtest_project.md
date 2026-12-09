# fund backtest project
Python project at D:\repository\fund for fund index backtesting and daily advice HTML generation.

## Entry Points
- `backtest.py --mode trade` dispatches to `backtest_trade_signals.py`; on success it calls `push.refresh_panel()` to refresh the advice panel, and failures only warn.
- `daily_sync_and_regen.py` syncs via `sync_market_duckdb.py --skip-stockdb` and runs `backtest.py --mode trade` when the max trade date advances.

## Advice Generation
- The full HTML template comes from `backtest_trade_signals.py`; `push.py` imports `refresh_daily_advice` from `backtest_html.py`, patches the daily-advice data block, and writes sidecar JSON.
- Generated outputs are `output/backtest/trade_inception_present.md` and `output/backtest/trade_inception_present.html`.
- `render_daily_advice_block(sections=None, generated_at=None, error=None)` embeds `DAILY_ADVICE_BY_CODE` from `build_advice_by_code(sections)`, defines `ADVICE_SIDECAR_SUFFIX = "_advice.json"`, creates `#advice-card-host` and `#advice-live-line`, and calls `window.syncAdviceCard()` when sections exist.
- `refresh_daily_advice(path, modules=None, *, generate=None)` calls `generate_reports(modules=mods or ["all"])`, writes the sidecar, atomically replaces the DAILY_ADVICE block via `_write_block`, renders an error block on exceptions, then re-raises.

## Client Data Contract
- `syncAdviceCard()` renders `DAILY_ADVICE_BY_CODE[indexSelect.value]` and calls `liveRefresh()`; Tencent quote parsing matches `v_[^=]+="([^"]*)"`, splits by `~`, and reads `price = parseFloat(fields[3])` and `prev = parseFloat(fields[4])`.
- `liveRefresh()` every 5s (`backtest_html.py:1101-1151`) updates `changePct/mult/amount` and the price row only; backend-generated `DAILY_ADVICE_BY_CODE` in `trade_inception_present_advice.json` supplies signals and conditions, and the sidecar re-renders them about every 120s.
- Recent commits added C3 trend-circuit-breaker card line breaks, a five-core-item metrics summary with sample subtitle, removed the capital-utilization scatter plot, fixed US C3 buy-cap wording, and displayed previous trading-day close and signals outside trading hours.

## Sell Configuration
- `DUAL_PE_CLEAR_SELL_ENABLED` defaults to True; the PE-percentile clear sell for STAR 50 and ChiNext has the highest priority and uses an OR relationship between market and own valuation.
- `DUAL_PE_CLEAR_SELL_PCT` defaults to 90.0 and is shared by STAR 50 (000688) and ChiNext (399006); it can be overridden via environment variable without code changes.
- Sell rules: broad-based indices and ChiNext use valuation-extreme take-profit (ChiNext also PEG); US indices use trailing take-profit plus valuation.

<!-- MEMORY_FIELDS
{
  "category": "software_project",
  "name": "fund_backtest_project",
  "source_extraction_id": "d1f4d4d3e2e247808dc5d56eca8d4c51",
  "peer_id": "github.com-tyvt-fund",
  "version": 6,
  "memory_type": "entities"
}
-->