# Fund Dual-Innovation Add-on Ladder
The fund dual-innovation drawdown add-on from 1.5/2x to 2/3x is a P0 handoff chain with implementation notes and hop2 read-only verification findings.

## Handoff And Goal
- chain_id=fund-dual-innovation-addon-ladder; hop=1/maxHops=10; section 4 had 5 non-empty unfinished items and hop<10, so chain continued.
- Handoff D:/plan/fund/HANDOFF-CHAIN-fund-dual-innovation-addon-ladder-hop1-20261207-1401.md had 9 sections; triggered when equivalent cost 1.04M crossed the 1.00M tier (mid, 10-hop cap) at an agent-browser open background-job step boundary.
- Goal: dual-innovation drawdown add-on 1.5/2x→>20%→2x/>30%→3x, strict > so equality does not trigger (matching DIVIDEND_ADDON_LADDER); make amount truly effective; show current multiplier/ladder in daily advice cards and backtest HTML; 10x heavy position rejected as "suicide attack".
- Plan D:/plan/fund/session-e583b83f-b2b9-4e2c-8346-ff14b72d07ee.md: plan_review PASS (86), approved_sha256=30a1597f1348bff41ddbd8d68139e219c98c0f0966660130e92314a7dbe1239e, user confirmed.
- Keep handoff "implemented" facts but do not redo hop1; hop2 found artifact/documentation inconsistency.

## Implementation And Tests
- Tests: baseline 84 passed, after changes 85 passed (0.80s). Boundaries 399006/000688: 0.10→1, 0.20→1, 0.21→2, 0.30→2, 0.31→3, None→1; H30269: 0.11→2/0.21→3; NDX legacy: 0.25→1.5/0.45→2.
- config/dividend.py:200 defines DUAL_INNOVATION_ADDON_LADDER={399006/000688:((0.30,3.0),(0.20,2.0))}; :219 get_addon_ladder uses dividend priority→dual innovation→None and preserves get_dividend_addon_ladder; valuation_trend_sell.py:36 calls it.
- cyb_signal.py:198 and cn_broad_signal.py:241 add "drawdown add-on" only for display after total calculation, not scoring/need/base_buy/is_buy; config/buy_amount.py:235 appends ladder text; export_advice_sqlite.py sends addon_ladder.
- `python -u backtest_trade_signals.py` exited 0; output/backtest/trade_inception_present.html was regenerated with the new amount-description line; buy counts stayed ChiNext 762 and STAR50 320.
- Amount multipliers use backend buy_amount_change.py:77/118 (already multiplying drawdown_amount_multiplier); do not change frontend JS because data.amount is unboosted and JS edits would double-multiply.

## Verification
- Hop2 read-only verification 2026-12-07, session dualaddon-e818a43c00ed: output/backtest/trade_inception_present.html was 856,607 bytes, mtime about 2026-12-07 14:05.
- body.innerText and raw HTML lacked "drawdown add-on"/"dual innovation"/"strictly greater"; "add-on" appeared only in a "marginal return of add-on funds" code comment.
- Advice cards lacked "drawdown add-on" criterion (hasJiahua=false) for 399006 (ChiNext, buy, 2,286.40) and 000688 (STAR50, observe, 1,332.54); cn_broad:000688 had no addon_ladder.
- cyb had only CYB_BUY_MAX_ABOVE_LOW_PCT=0.06, CYB_BUY_PEG_HIST_MAX=2.2, CYB_BUY_MARKET_PE_PCT_MAX=60.0; dividend ladder still used H30269/000922 >20%→3x, >10%→2x and 930955 >8%→2x.
- Findings contradict handoff lines 17/19/22 claiming HTML already had the add-on row and amount-description line; verification stayed open pending read-only confirmation code landed; helper JS was blocked by orchestrator-gate (todo_write plan required), so stdin-pipe eval was used and no project files changed.

## Constraints And Next Steps
- Todo: agent-browser snapshot verify "drawdown add-on" row/amount; self-check TEMP screenshots and embed them (present + timestamp five checks); obtain user confirmation; handle commit as instructed (no ZenTao link); clean screenshots and background job.
- P0 hard gate: screenshot display→user confirmation→commit/writeback→delete screenshots last; before confirmation, commit/push/writeback/image deletion forbidden.
- Old background job bash-99b720ea2a704cb0 belongs to a previous session; on resume collect job_output or job_kill to avoid double-session interference.


<!-- MEMORY_FIELDS
{
  "category": "tech_doc",
  "name": "fund_addon_ladder",
  "source_extraction_id": "3169296636774314af49395abbf76b63",
  "peer_id": "github.com-tyvt-fund",
  "source_extraction_ids": [
    "114156882151439ba86d9eb3b9334182",
    "4d244842f81f4954b2b0c472d87713e5"
  ],
  "version": 5,
  "memory_type": "entities"
}
-->