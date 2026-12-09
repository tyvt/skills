# Dividend Chart Price Index Handoff
This entity records the 2026-12-07 fund repository handoff, scheduling, implementation, and validation for using each dividend index's own price-index points in HTML charts.

## Chain And Termination
- chain_id=红利图表改价格指数; hop1 document `D:/plan/fund/HANDOFF-CHAIN-红利图表改价格指数-hop1-20261207-1534.md` had 9 sections; new sessions first read section 9, reported goal/todos, and treated the document as authoritative over context.
- The hop1 schedule was `schedule-6fa9deef-ca7d-45fa-a6ca-f525f837ea99` (RRULE FREQ=DAILY COUNT=1, target=new_once, local 2026-12-07 15:33:06 Asia/Shanghai, status=active); new session was `session-19f535a9-5bc2-4255-9dbe-db8e7de43de8`, cwd=`D:/repository/fund`, agentPreset=standard.
- The hop3 document was `D:/plan/fund/HANDOFF-CHAIN-红利图表改价格指数-hop3-20261207-1538.md`; section 5 P0 made the chain have no maxHops or last hop, with termination only when section 4 was clear or section 9 was achieved; historical maxHops=10, hop>=10 termination, and last-hop flags were invalid.
- Completion required `dad5adb` (or a rebased new SHA) pushed to origin/master with matching remote SHA; once the only todo cleared, report chain termination and schedule no next hop; there was no Zentao link and no writeback.
- At 2026-12-07 15:41:26, NOW was obtained; connectivity and fetch succeeded but push failed due to a github.com:443 timeout of about 21s; hop4 scheduling was being prepared, and the DTSTART command exited 2 from an MSYS shell syntax error with no scheduling completion observed.

## Goal And Constraints
- Original goal, verbatim: 「回测用的数据保留，HTML里面用实盘数据，和实时数据对齐」; 「三个红利指数都要对应自己的价格指数」.
- Acceptance: backtest return logic unchanged; HTML chart price series used each dividend index's own price-index points, aligned with intraday real-time price; the three indices corresponded without serial misalignment.
- Equivalent cost 1.12M crossed the 1.00M tier (mid, 10 hops) and forced P0 handoff; because it was at a step boundary and frontend validation was complete, handoff was allowed.
- User confirmation of validation authorized commit/push, with no second question; plan `D:/plan/fund/session-7dc8a3f7c1a4.md` had approved_sha256=`7b33a7c3af2adce3e8ac3c83ae3e8b5996aa805d57ec56c504f4afaa58f273f9`, version=2, and was user-confirmed; do not rerun it.
- Hard constraints: mappings H30269/H20269, 000922/H00922, and 930955/H20955 were independent; `valuation_price_col="total_return_close"` at `backtest_trade_signals.py:561,574`, `buy_amount_ranking.py:129`, and `backtest_break_even.py:151` stayed unchanged.

## Implementation And Verification
- `backtest_trade_signals.py:971` dividend branch changed `price_col="total_return_close"` to `price_col="close"` as a single replacement; backtest return logic stayed unchanged.
- `PYTHONPATH=. python -m pytest tests/test_backtest_html.py -q` passed 14 tests before and after; data assertions were H30269=11341.04, 000922=5432.61, 930955=11739.67, no NaN, MATCH=True, and total-return values 25038/11855/23682 absent.
- `output/backtest/trade_inception_present.html` rebuilt with exit 0 at 15:21:14; HTML `ALL_DATA` closes matched the same values with no NaN; agent-browser produced three screenshots; the user confirmed validation passed; intraday price vs last value difference equaled the daily gain.
- Local commit `dad5adb` (`dad5adba8c619f8dda737c3c3eeefc44935c4e1e`) succeeded with 1 file changed (1+/1-), only `backtest_trade_signals.py`; precommit `git-ab.mjs D:/repository/fund master` without `--fetch` showed ahead=0/behind=0 and upstream=origin/master.
- Cleanup removed `.task-state/regen-tr.log` and three TEMP screenshots and verified removal; `job_list` had no background jobs and old job `bash-9407ef5133774c5b` needed no stop; there was no `git add -A`, and `.cursor/rules/*` deletion, `.plan` deletion, and untracked `_review.json` were not added.

## Pending Push And Pitfalls
- Remaining todo: after network recovery, only push (local ahead=1/behind=0, no rebase needed), then run `git ls-remote origin master` and verify the remote SHA; if remote had new commits, use `git-ab.mjs D:/repository/fund --fetch master`, and if behind>0, run `git pull --rebase` before pushing; commit was done and must not be repeated.
- Network: github.com:443 was unreachable across hops; hop3 `git ls-remote origin master` failed in 21s with exit 128; the current session's ls-remote returned `358f7c32e6c76f285d8b5f30bbdecccfac9b9840 refs/heads/master` EXIT=0 and fetch showed HEAD=`dad5adb` behind=0/ahead=1, but push/ls-remote timed out in about 21s with PUSH_EXIT=128; there was no proxy config (http.proxy/https.proxy empty, no proxy env).
- Each hop should run only one lightweight connectivity check (`git ls-remote origin master`) and push if it succeeds; do not retry several times in one session; `git-ab.mjs --fetch` fails when the network is down, so local ahead/behind checks omit `--fetch`.
- File reading: do not use `viking:// read` for local files (INVALID_URI); use a text line reader for `.md` handoff documents; `read_image` only supports PNG/JPEG/WebP/GIF.
- `ALL_DATA` was not a `window` global (JS closure), so do not assert with `window.ALL_DATA`; `agent-browser select @e3 "930955"` did not work and the full label was required; verification was complete, so do not redo method argument, unit tests, real validation, or local commit.


<!-- MEMORY_FIELDS
{
  "category": "tech_doc",
  "name": "dividend_index_handoff",
  "source_extraction_id": "4f81b4940a734a85835018a0bb6be65e",
  "peer_id": "github.com-tyvt-fund",
  "version": 4,
  "memory_type": "entities"
}
-->