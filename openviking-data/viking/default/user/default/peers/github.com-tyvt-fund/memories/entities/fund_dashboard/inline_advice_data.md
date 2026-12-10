# Inline Advice Data Plan（记录）


# Inline Advice Data Plan
The fund repository at `D:\repository\fund` is replacing SQLite with Python-inlined baseline data in the generated backtest HTML, as confirmed on 2026-12-07.

## Decision And Scope
- Original user request: stop the scheduled task, move computation fully to the frontend, and first store history in SQLite.
- Latest confirmation supersedes SQLite: Python writes baseline data directly into HTML; SQLite, sql.js, and wasm are canceled.
- Frontend JS reads inline data, recomputes with Tencent real-time prices, and keeps display behavior unchanged.
- Keep daily regeneration schedule `schedule-5d62b849...`; intraday refresh schedule `schedule-bd88c4df...` was deleted and is not rebuilt.
- Completion: seven cards work by double-clicking HTML with inline baseline plus live-price frontend recomputation; agent-browser(file://) screenshot is user-confirmed; no active intraday task, daily task retained, process artifacts cleared.

## Plan State
- Approved plan: `D:\plan\fund\session-c34f6d7d19f8.md` v2, session `session-c34f6d7d19f8`, approved_sha256 `359ccad88f66b82df5b94ef764fa645a12844a77a65f73d0e7f889d2d68f3942`, human_confirmed true, risk medium, review_override false.
- Do not rewrite, resubmit, or reuse old approval `612d68fc...`.
- Chain id `fund-frontend-sqlite-advice`, hop 6/10; static baseline PY_EXIT=0 and NODE_EXIT=0 passed; at hop6 handoff the new scheme was not implemented or verified.
- 交接 document: `HANDOFF-CHAIN-fund-frontend-sqlite-advice-hop6-20261207-1126.md`; if the hop limit is reached again, hand off at hop 7.
- Before implementation, grep-verify the sections source and advice block insertion point.

## Cleanup And Gates
- Back up `output/backtest/advice_history.sqlite` to a timestamped `$env:TEMP` path and record it before cleanup.
- Only after glob confirms no residual references and daily regeneration works, delete `serve_advice.bat`, `web/vendor/sql-wasm.js/.wasm`, SQLite, and vendor copies; otherwise keep them.
- P0 gate: without a new screenshot and user confirmation, do not 提交 or push; no Zen Tao link exists, so after confirmation still ask the 提交 method.
- After user confirmation, clean process artifacts and stop background tasks.
- Validate with `py_compile` and `node --check`; regenerated HTML must contain `window.__ADVICE_INLINE__`, basis=7, inline script before engine, and no sql-wasm or advice_history.sqlite.
- E2E uses mcp_gateway agent-browser(file://), timestamped `$env:TEMP` screenshot, read_image self-check, then present evidence with `!验证证据` in the same message and ask_user_question confirmation.
- Known pitfalls: agent-browser CLI hangs; do not full-repo grep because embedded HTML can return 66k tokens; do not touch dirty files `?? _review.json` or `?? docs/backtest_validation.md`.


<!-- MEMORY_FIELDS
{
  "category": "fund_dashboard",
  "name": "inline_advice_data",
  "source_extraction_id": "5f929588a4984ffe9767b741e3aaa2bf",
  "peer_id": "github.com-tyvt-fund",
  "version": 3,
  "memory_type": "entities"
}
-->