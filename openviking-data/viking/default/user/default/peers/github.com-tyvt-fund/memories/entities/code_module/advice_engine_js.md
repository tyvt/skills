# advice_engine.js
web/advice_engine.js is the tracked JavaScript asset used by the fund backtest panel's daily advice cards.

## Facts
- It is tracked in the fund repository at `web/advice_engine.js`.
- On 2026-12-07 it had 262 lines and no `</script>` sequence, so it was considered safe to inline into generated HTML.
- The inline-advice work reported inserting 10,003 JavaScript characters into `output\backtest\trade_inception_present.html`.

## Planned Changes
- For the inline-data plan, `loadDb` fetch, initSqlJs, and `file://` guards were to be removed.
- The engine was to read `window.__ADVICE_INLINE__` into state and call refresh.
- `fetchQuote`, `computeCard`, and `renderCard` were to be preserved.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "code_module",
  "name": "advice_engine_js",
  "source_extraction_id": "5f929588a4984ffe9767b741e3aaa2bf",
  "version": 1,
  "memory_type": "entities"
}
-->