# Advice Timestamp Format
The fund repository's 2026-12-07 work formats the advice_engine.js timestamp field so strict 14-digit values become readable datetimes while other values stay unchanged.

## Plan And Review
- Session ran 2026-12-07 06:11-06:14 in `D:\repository\fund`; this is a pure Python project with no `package.json` or build script, so the build-gate `npm run build` did not apply and the baseline used Python syntax checks plus tests.
- Plan file `D:\plan\fund\session-45b89772-34b1-4677-b4a6-40ca3660d30f.md`; review PASS 76/100 by cursor/grok-4.7@256k with 0 P0 blockers, approved_sha256 `41922398f041777189f60e8e9434adab931184c311846a8e443d95302b88c0ee`, approved_version 1.
- Review raised 3 P1 issues: add node assertions for 14-digit/dashed/empty inputs, reuse the existing third-block formatting, and specify the regeneration command with inline-output validation; the user then confirmed implementation.

## Implementation
- `web/advice_engine.js:54` was changed from `var time = f.length > 30 ? f[30] : null;` to a formatted version: only strict 14-digit values convert to `YYYY-MM-DD HH:MM:SS`, others stay unchanged.
- The third block's formatting function loads later than the first block and could not be called directly, so the same rules were reimplemented to keep both aligned.
- No JS test file was added to the repository; a one-time node assertion script was used instead.

## Verification And Regeneration
- Baseline passed: `py_compile` OK, `node --check` OK, 13 tests passed in 0.45s.
- Node assertions all PASS for 14-digit, dashed, and empty inputs: `20261207140633` became `2026-12-07 14:06:33` while dashed and empty values stayed unchanged.
- `backtest_html.py` is a called module without an independent entry; `save_backtest_html` preserves the existing daily-advice block, so a full `python backtest.py -m trade` regeneration was unnecessary.
- `push.py` refreshed `output\backtest\trade_inception_present.html` with real-time data and exited 0; checking that the inline JS contained the new logic was still pending at handoff, with nothing committed or pushed.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "project",
  "name": "advice_timestamp_format",
  "source_extraction_id": "d0c1a38f672f4fff8bc57b546a2c8492",
  "version": 1,
  "memory_type": "entities"
}
-->