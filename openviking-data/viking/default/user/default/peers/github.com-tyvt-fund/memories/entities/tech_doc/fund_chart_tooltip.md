
# Fund Chart Tooltip Daily Metrics Handoff (Hop 8)
This entity records the 2026-12-08 fund repository hop 8 handoff state, implementation verification, and pre-commit validation gate for historical hover metrics.

## Chain And Status
- chain_id=fund-chart-tooltip-daily-metrics; current hop=8/maxHops=10; current document `D:/plan/fund/HANDOFF-CHAIN-fund-chart-tooltip-daily-metrics-hop8-20261208-1548.md` had 72 lines, revision `73e9d17118c05c5bb6caf12a87ca48401ea843669087c600511763e71e289e7f`, bytes=11452; session time was 2026-12-08 07:50-07:51, cwd=`D:/repository/fund`; the document was authoritative and this chain followed maxHops=10.
- This hop handed off at a clean step boundary because cumulative equivalent cost 1.01M crossed the 1.00M mid tier with a 10-hop cap; browser validation was blocked by tool issues, not mid commit/build/ask; the validation gate only decides whether commit is allowed and does not prevent truthful handoff; hop1-hop7 were archived and must not be redone.
- Historical hop7 document `D:/plan/fund/HANDOFF-CHAIN-fund-chart-tooltip-daily-metrics-hop7-20261208-1533.md` had 78 lines, revision `97deb0cb…`, bytes=12136, session 2026-12-08 07:34; it was delivered by schedule-1fe126d3-4a2d-41e0-b573-328a27d4c263 (RRULE DAILY COUNT=1, DTSTART Asia/Shanghai 2026-12-08 15:34:19) to session-fc392ba7-a44b-447a-b413-fd757cd8e6a3, deliveredAt 2026-12-08T07:34:20.797Z, status=ended.
- Approved plan `D:/plan/fund/20261208-1522-chart-tooltip-real-daily-metrics.md` was approved, human_confirmed true, approved_sha256=f1034de098acc445523c30ce0557d75c81cdab73e7476e17fb89aa5d43b8bb5c, approved_version 1, plan_review PASS 84/100; do not rerun plan_review or human confirmation.
- Current code, tests, regeneration, and data-layer verification had all passed but were uncommitted; worktree master was dirty, HEAD `799eba367a5c`, with dirty files including hop4 half-work, this hop's changes, and regenerated HTML; before commit use submodule-commit/repo-safety scope checks; if the cap is hit again with section 4 unfinished and hop<10, hand off hop9 with document path, section 9, chain meta, and one-sentence goal; if section 4 is clear or hop>=10, terminate without scheduling.

## Acceptance And Completion
- The user wanted chart hover to show all same-day metrics with each metric on one line; each index has different metrics; US and dividend indices have no doubling logic, only dual-innovation indices do; historical dates show that day's values; a buy day must show conditions met then, not today's non-compliant values.
- Acceptance: hovering historical trading day D shows D's true metric readings (different per index), D's pass state (buy day shows conditions met at that time), D's change percentage, and D's dual-innovation multiplier only for 399006/000688; dividend and US indices have no multiplier row; the hop4 "today's values unchanged" rule is invalid.
- Three early rules were confirmed and must not be asked again: each index has different metrics, dividend/US have no multiplier, and historical dates use true values; the changePct and dual-innovation multiplier rule (only 399006/000688) is unchanged.
- Completion required frontend hover multi-date screenshots in-session plus user confirmation plus code committed and pushed plus temporary cleanup; pytest, node --check, regeneration, and data-layer verification had passed and must not be redone.

## Implementation And Verification
- Daily criteria generator landed in `backtest_buy_signals.py`: L518 `_daily_criteria_snapshot` (row to evaluator snapshot with `row_field` daily values), L565 `_criteria_to_rows` (filter applicable and flatten display_rows), L589 `_dividend_daily_criteria` (dividend bool evaluator self-assembles detail and B gate reads `describe_dividend_b_gate`), L645 `daily_conditions_by_code(code,panel,kind,...)` with kind in cn_broad/cyb/us/dividend and exceptions/missing columns returning [] without hard failure.
- Data channel: `backtest_buy_signals.py:1004` `build_daily_table_range` added `cond_by_date=None`, and L1050 wrote `cond_json` via `json.dumps` without affecting existing 5-column callers; `backtest_trade_signals.py:902` imported the generator, L914 `_maybe_add` added `cond_kind/cond_growth`, and dividend/cn_broad/cyb/us passed parameters at L966/987/1001/1019, with us using `cond_growth`.
- Exposure and advice: `backtest_html.py:314/320/326/330-334/360` `_table_to_series` parsed `cond_json` to `cond_by_date` and `build_chart_payload` exposed it; `backtest_html.py:485/499-507` `build_advice_by_date` preferred D-day real criteria (name/passed/detail direct), falling back to recompute when missing or empty.
- Test changes: `tests/test_backtest_html.py` test `test_build_advice_by_date_recompute_and_lookback` removed the rejected "no recompute, unchanged percentile 20%" assertion and instead asserted that the window changes by date; new `test_build_advice_by_date_uses_daily_conditions` verified daily detail/passed change with date and buy day passes.
- Verification results: `py_compile`=COMPILE_OK, `pytest tests/test_backtest_html.py -q`=22 passed, `node --check`=JS_OK, `python backtest.py -m trade` EXIT=0; `output/backtest/trade_inception_present.html` was 10.8MB with seven indices through 2026-12-04/07; `ADVICE_BY_DATE` was complete for seven indices, daily conditions truly varied (H30269 2901 days/2843 variants, 000922 2876 variants, 930955 2261 variants), buy days all passed (H30269 1049/1049, 000688 320/320, 399006 763/763, NDX 1005/1005, unmatched 0), non-dual-innovation mult=None, and `ALL_DATA` contained `cond_by_date`; `buildAdviceTipLines(code,date)`/hover passing `labels[idx2]` was already hop4 structure and was not changed this hop.

## Validation Gate And Pitfalls
- Frontend gate: use agent-browser to open `file:///D:/repository/fund/output/backtest/trade_inception_present.html`, hover the same index on a buy day and a non-buy day, confirm tooltip metric readings change by date, buy day shows conditions met then, and dividend/US have no multiplier row; save viewport screenshots to `$env:TEMP` with timestamps, self-check with read_image/analyze_image, present and embed the forward-slash absolute path `<C:/Users/用户/AppData/Local/Temp/图-YYYYMMDD-HHMMSS.png>` in the body, then ask_user_question.
- After confirmation: show screenshots and get user confirmation before committing; no Zentao link or writeback; confirmation authorizes commit and push with no second commit-method question; if the user says not to commit, follow that; delete repository `.tmp_fundchart_verify.sh`, and clean `$env:TEMP` evidence such as fc_test.png/fundchart_verify.log only after user confirmation and commit.
- agent-browser is a `.cmd` wrapper, so MSYS bash direct exec returns 126 and `cmd.exe /c "agent-browser ..."` is required; opening with the URL hangs because the 10MB HTML and external quote requests never idle, so use `open --session X` blank page, then `network route '*' --abort --resource-type fetch/xhr`, then `navigate <url>`; pass `--session <name>` in each independent shell, do not job_kill browser sessions, and use viewport screenshots because `--full` loses hover tooltips; hop9 should use the cmd.exe wrapper and step navigation without more trial-and-error.
- Do not rerun plan_review, human confirmation, pytest, node --check, regeneration, or data-layer verification; do not full-repo grep or read the whole `trade_inception_present.html`, only narrow grep; there was no `task-watchdog.ps1`, so long tasks use `ops_bash run_in_background` plus `job_output`.
- Windows time uses `date +%Y%m%d-%H%M%S` in MSYS; schedule DTSTART uses `Get-Date -Format 'yyyyMMddTHHmmss'` with TZID=Asia/Shanghai in pwsh/host, calculated now +10-20s (<=30s) and later than the current time, target=new_once, and the new schedule appears at the top; a previous ask_user_question waited about 330s, so ask once with default options.




<!-- MEMORY_FIELDS
{
  "category": "tech_doc",
  "name": "fund_chart_tooltip",
  "source_extraction_id": "4f81b4940a734a85835018a0bb6be65e",
  "peer_id": "github.com-tyvt-fund",
  "version": 10,
  "memory_type": "entities"
}
-->