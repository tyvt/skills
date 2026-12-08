# backtest_html.py
backtest_html.py is the fund repository Python module that generates self-contained backtest HTML with charts and refreshes only the daily-advice block while preserving chart data.

## Implementation
- Located at `D:\repository\fund\backtest_html.py`; imports `json`, `os`, `re`, `tempfile`, `date`/`datetime`, `escape`, `Path`, `pandas as pd`, and `BUY_AMOUNT_CHANGE_MAX_MULT`, `BUY_AMOUNT_CHANGE_MIN_MULT`, `BUY_AMOUNT_CHANGE_SENSITIVITY`, `BUY_AMOUNT_DEFAULT`.
- It generates a self-contained HTML line chart with close-price trend, buy/sell markers, and time-range filtering; no payload produces minimal HTML with the daily advice block, `_DAILY_ADVICE_CSS`, and a no-chart-data message.
- `render_backtest_html(title, daily_tables, *, start_date=None, end_date=None, subtitle="", return_pct_by_code=None, daily_sections=None) -> str` builds `payload = build_chart_payload(daily_tables)`, sorts codes with `sort_codes_by_return`, derives sorted `all_dates`, uses `date.today()` fallback, and serializes `data_json` with `json.dumps(payload, ensure_ascii=False)`.
- `DAILY_ADVICE_START` is `<!--DAILY_ADVICE_START-->` and `DAILY_ADVICE_END` is `<!--DAILY_ADVICE_END-->`; CSS covers `#daily-advice` cards, signal states, condition rows, and tooltip details.
- `render_backtest_html` reads `advice_engine.js` and `chart_canvas.js` from `web/` for injection into generated HTML.

## Save and Refresh
- `save_backtest_html(path, title, daily_tables, *, start_date=None, end_date=None, subtitle="", return_pct_by_code=None, daily_sections=None) -> str` writes HTML and returns the path; when `daily_sections` is None and the target exists, it reuses an existing block found by `_DAILY_ADVICE_RE` to keep rewrites idempotent.
- Otherwise it renders daily advice from `daily_sections`, calls `render_backtest_html(...)`, replaces the placeholder, creates parent directories, and writes UTF-8.
- `_DAILY_ADVICE_RE` matches the region between the markers with `re.DOTALL`.
- `_write_block(target, block, *, strict, original=None)` replaces one marker block, inserts by anchor when no marker exists, and aborts when more than one marker exists; multiple marker blocks cause a RuntimeError and prevent writing.
- `refresh_daily_advice(path, modules=None, *, generate=None)` regenerates sections, renders the block, writes the advice sidecar from `build_advice_by_code(sections)`, replaces the block using the original text, and returns the target path; it is designed for scheduled refreshes needing observable failures and atomic writes.
- If `generate` is omitted, `refresh_daily_advice` imports `generate_reports` from `report` and calls it with `modules` or `["all"]`; on generation failure it renders an error block, writes it with `strict=False`, and re-raises.
- The call chain remains `backtest_trade_signals.py:1387 save_result(daily_tables=...)` to `save_result` L1294-1313 to `save_backtest_html` L1232 to `render_backtest_html` L396.

## Advice Block and Inlining
- `render_daily_advice_block(sections=None, generated_at=None, error=None)` at L190-218 injects `window.__ADVICE_INLINE__` from `build_inline_payload(sections)` via `json.dumps(..., ensure_ascii=False)` with `</` escaped; it renders `<div id="advice-card-host"></div>` and `<p id="advice-live-line" class="advice-live">`.
- The block calls `window.syncAdviceCard()` on success, shows an escaped error on failure, and with no advice sections shows an empty state/pending-refresh message directing the reader to run `push.py`.
- `write_advice_sidecar(html_path, by_code, generated_at=None)` writes an `advice_history.sqlite` sidecar containing `generatedAt` and `byCode`.
- `_advice_change_and_amount(section)` parses realtime change percentage from report text and computes multiplier and amount using `buy_amount_change.change_multiplier` and `config.BUY_AMOUNT_DEFAULT`.

<!-- MEMORY_FIELDS
{
  "category": "code_module",
  "name": "backtest_html_py",
  "peer_id": "github.com-tyvt-fund",
  "source_extraction_ids": [
    "2bad360c24cf4e58ab82b7dbffc46037",
    "90e429f55a9b48059dfbcf02caa6e214"
  ],
  "source_extraction_id": "d617b639fad84382a516af21d0e9c9c4",
  "version": 5,
  "memory_type": "entities"
}
-->