# Remove US Scaling Handoff
This entity records the 2026-12-09 fund repository handoff (hop 1) to remove US daily up/down scaling and align NDX/SPX backtest totals with the generated HTML.

## Chain And Goal
- chain_id=移除美股涨跌缩放对齐HTML回测; hop=1/maxHops=10; P0 handoff came from cumulative equivalent cost 1.01M crossing the 1.00M mid tier; new sessions must first report goal/todos and check section 4/hop limit; document `D:/plan/fund/HANDOFF-CHAIN-移除美股涨跌缩放对齐HTML回测-hop1-20261209-145723.md` is authoritative.
- The user first asked to verify that all HTML indicators and data matched the backtest; after verification the user decided to remove US up/down scaling completely and leave dividend drawdown untouched.
- Acceptance: NDX=50300 and SPX=41200 total investment in both backtest and HTML, both equal to fixed 50 x buy count; the other five indices unchanged; dividend drawdown rule unchanged; code committed and pushed.
- The user confirmed "confirm implementation" and "commit and push"; no second commit-method question; this is a backend backtest data/generation change, so no frontend screenshot gate; plan approval is complete and plan_review/human confirmation must not be rerun.

## Findings And Plan
- The completed read-only check found buy and sell counts matching for all seven indices; total investment mismatches were NDX 50300 vs 54935 and SPX 41200 vs 42121; dividend three-index maximum drawdown differed and is intentionally deferred.
- Root cause: the chart side at `backtest_buy_signals.py:689/716` fixed US amounts to `US_DAILY_DCA_AMOUNT`; the main backtest side at `backtest_trade_signals.py:709/725` scaled US amounts through `resolve_simulate_amount`.
- Plan `D:/plan/fund/session-b5ae4392-a322-4c1b-aef6-bb8cc205de12.md` was approved with sha256 `976cdd01771741bd22838312da1b7a0501098a57728694e2305290f4d689fb06`, status approved, human_confirmed true, plan_review PASS 84/100 with 0 P0.
- The code guard landed at `buy_amount_config.py:47-49`: after `base_amt<=0`, `if str(code).strip().upper() in {"NDX", "SPX"}: return base_amt`; it was written to disk but initially unverified and uncommitted.
- Baseline before the change: browser `simulateTradeStats` showed NDX 1006 buys / 50300 invested and SPX 824 buys / 41200; report `.md:49` showed NDX 54,935 and SPX 42,121; regeneration should produce 50300/41200.

## Current Progress
- Targeted tests passed: `tests/test_us_trend_fuse_dca.py` 9 passed in 0.73s and the full suite 130 passed in 1.06s; tests assert NDX/SPX index and chart simulated amounts are 50, 000922 remains 777, `US_DAILY_DCA_AMOUNT=50`, and `US_TREND_STOP_NEAR_HIGH_PCT=0.05`.
- A worktree snapshot showed `D:/repository/fund | master | dirty=16 | 3f8251ed4340`; backtest entrypoints were narrow-read around `backtest_trade_signals.py:1308/1333/1403`.
- Remaining work: background-regenerate `python backtest_trade_signals.py`, compare embedded `ALL_DATA` with `.md` trade stats item by item, verify the other five indices unchanged, then add only relevant files and commit/push.
- Regeneration is a >30s long task requiring background execution plus heartbeat/watchdog; the earlier cost cap occurred before verification, not because of a test failure.

## Constraints And Pitfalls
- Do not rerun the completed verification script; `_verify_html_vs_backtest.py` was deleted and must not be recreated.
- Do not full-repo grep or read the whole `trade_inception_present.html` (13MB, 1458 lines); use narrow offset/limit reads or browser evaluation.
- Commit only `buy_amount_config.py` and regenerated artifacts; exclude existing dirty files `README.md`, `tests/test_sell_a_plan.py`, `backtest_html.py` changes, and untracked scripts/directories.
- `backtest_html.py` has an unrelated uncommitted change deleting the fwdGap6m statistics row; do not include it and do not roll it back.
- Before pushing, confirm submodule/branch state; file anchors are `buy_amount_config.py:47-49`, `backtest_buy_signals.py:689/716`, `backtest_trade_signals.py:709/725`, and `output/backtest/trade_inception_present.html/.md/_advice.json`.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "tech_doc",
  "name": "remove_us_scaling",
  "source_extraction_id": "4f81b4940a734a85835018a0bb6be65e",
  "version": 1,
  "memory_type": "entities"
}
-->