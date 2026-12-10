# Advice Engine JS（记录）
`D:\repository\fund\web\advice_engine.js` is the pure-frontend advice recalculation engine for the fund backtest panel as observed on 2026-12-07.

## API And Init
- The file exposes `window.AdviceEngine` with `load`, `refresh`, `parseTencentLine`, `computeCard`, and `_state`.
- It calls `loadDb()` on DOMContentLoaded when the document is still loading, and immediately otherwise.
- `state` starts as `{ db: null, basis: {}, config: {} }`.

## Data And Quotes
- `DB_FILE` is `advice_history.sqlite`, `WASM` is `vendor/sql-wasm.wasm`, and `loadDb()` fetches the SQLite file, initializes sql.js, reads config key/value rows and basis code/payload rows into state, then calls `refresh()`.
- If `initSqlJs` is undefined, `loadDb()` sets the live line to "sql.js 未加载"; SQLite load errors set the live line to "SQLite 加载失败: ...".
- `refresh()` iterates every `state.basis` code; without `tencentSymbol` it renders from `baseClose` with 0% change, and with a symbol it fetches a Tencent quote, renders the latest-close fallback if unavailable, otherwise sets the live line and renders a recomputed card.
- `fetchQuote()` calls `https://qt.gtimg.cn/q=<symbol>&_=<timestamp>`, uses a 6000 ms callback timeout, and removes the injected script after 8000 ms.
- `parseTencentLine()` splits the payload on `~`, reads price from field 3, previous close from field 4, and time from field 30, returning price, prev, pct, and time.

## Card Rendering
- `renderCard()` targets `advice-card-host` and `advice-live-line`, escapes `& < > " '`, and renders an `.advice-card` with title/name/code, signal, and condition rows.
- Condition rows use `.cond-row`, `.cond-ok` or `.cond-fail`, `.cond-mark`, `.cond-name`, optional `.cond-info`, and `.cond-detail`.
- There is no `indexSelect` binding in `advice_engine.js`; `refresh()` renders every basis code into the single card host, so the last rendered code wins.
- `changeMultiplier()` reads BUY_AMOUNT_CHANGE_SENSITIVITY with default 10 and BUY_AMOUNT_CHANGE_MIN_MULT/MAX_MULT defaults 0.5 and 2; `drawdownMult()` uses `config.dividend[code].addon_ladder` or thresholds 0.35→2 and 0.25→1.5.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "codebase",
  "name": "advice_engine_js",
  "source_extraction_id": "b67e26fa3a8b4068af19a61cbc437b2a",
  "version": 1,
  "memory_type": "entities"
}
-->