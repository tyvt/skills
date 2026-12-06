# Dual-Layer Take-Profit Handoff Chain
This entity records the 双创双层止盈落地 chain from the hop1 handoff through hop2 completion and termination.

## Goal And Acceptance
- chain_id=双创双层止盈落地; the hop1 handoff set hop=1 and maxHops=10, while AGENTS.md later meant the hop limit should not block continuation; acceptance required changed-file py_compile, tiered unit tests, a full backtest with no abnormal buy counts plus output comparison, and a local commit.
- Buy side kept the existing broad-market gate unchanged; sell side changed to: own PE percentile≥85% and floating profit≥50% sell 50%, own PE percentile≥95% or a 15% pullback from the post-trigger high liquidate all.
- The new rule was default-enabled to replace old trailing take-profit; old trailing take-profit was fallback only when the extreme-sell switch was disabled.
- Committing was local-only with no push, and a full backtest had to run before commit.
- The plan was already reviewed, confirmed, and approved by SHA, so no new plan was needed.

## Hop1 State And Wiring Gap
- Hop1's only code change expanded the `cyb_signal.py:35` import to multiple lines and added `ExtremeSellTracker`; other integrations, tests, backtest, and commit were untouched.
- Hop1 unfinished section 4 items were: integrate `ExtremeSellTracker` in `cyb_signal.py`; cache the tracker by code and integrate selling in `cn_broad_signal.py`; normalize sell results and support partial fractions including the chart column in `backtest_trade_signals.py`; run py_compile/tiered unit tests/full backtest; check dirty files and commit locally.
- The real trade backtest uses `sell_trailing.py:150 simulate_trades_trailing`, not `backtest_trade_signals.py:432 simulate_trades`; its `valuation_sell_fn` parameter was never consumed, so the new sell rule would not fire there.
- Changing only `backtest_trade_signals.py:432` would not trigger new sells; the handoff recorded this in sections 3/8/9, and a gate check flagged whether `cn_broad_sell_enabled` might block the new extreme sell.
- At the 2026-12-06 cost ceiling with section 4 non-empty, hop1 wrote `D:/plan/fund/HANDOFF-CHAIN-双创双层止盈落地-hop2-20261206-1259.md` and did not terminate; the next hop was scheduled for 2026-12-06 13:00:35 as new_once with `session-3fd64bd7…`, and would hand off again to hop3 if it hit the ceiling.

## Hop2 Implementation
- Hop2 wired the tracker and normalized result-dict path through `cyb_signal.py`, `cn_broad_signal.py`, `sell_trailing.py`, and `backtest_trade_signals.py` across eight files; decision/sell functions kept the `(is_sell, reasons)` format, and `_normalize_sell_result` accepted dict/bool/None to prevent chart-column dict truthiness from always marking sells.
- `simulate_trades_trailing` now calls `valuation_sell_fn(row)` inside the loop and performs fraction-based partial sells.
- Because panel rows had `close`/`pe_percentile` but not `recent_signal_buy_avg`/`peak_since_last_buy`, hop2 injected the engine's live `avg_cost`/`peak_since_buy` under those exact tracker keys; tracker state was cleared by passing cost=0 when units reached zero to avoid false A-after-drawdown sells on the next buy.
- Realtime `evaluate_cyb_signal` received only `close`/`pe_percentile`, so its shared tracker call returned empty without advancing state; `cn_broad` buy-path snapshots also lacked price fields, so only the valuation path advanced tracker state, with no double-advance or realtime regression found.

## Hop2 Verification And Termination
- py_compile passed; 15 focused unit tests passed, covering PE 85/95 boundaries, insufficient floating profit, A-after-drawdown, idempotency, missing PE, and switch-off fallback.
- The first full `python backtest.py --mode trade` run had 0 sells for CYB and KC50 because tracker cost/peak fields were missing; after injecting internal cost/peak and clearing state at zero units, the rerun had CYB 762 buys / 2 sells / +41.6% and KC50 320 buys / 2 sells / +56.3%, with buy counts matching baseline and sells triggered.
- No build was run because the Python project had no JS changes; TEMP backtest logs were cleaned and no lingering jobs remained.
- Dirty-file review excluded `_review.json` and `docs/backtest_validation.md` as others' untracked files; `output/` artifacts were gitignored; only intended files were committed locally as `d029ff9`, with no push.
- Section 4 unfinished items were cleared and the chain goal was achieved, so the assistant terminated the chain without writing a hop3 handoff or scheduling another hop; workspace master was ahead 10 including the local commit.


<!-- MEMORY_FIELDS
{
  "category": "tech_doc",
  "name": "dual_takeprofit_handoff",
  "source_extraction_id": "cd3ef84187bd46dc93eacada1668ef68",
  "peer_id": "github.com-tyvt-fund",
  "version": 2,
  "memory_type": "entities"
}
-->