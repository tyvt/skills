# Break-even Extreme Scenario Test
The investment-push project added a break-even-time extreme scenario test on 2026-12-06; its final requirement is Markdown-only output with no HTML panel.

## Goals And Metrics
- Original goal: time-series tracking of absolute break-even time, longest underwater time, and deepest floating-loss time coordinates; compare systematic low-position DCA, ordinary fixed-day DCA, and first-day lump-sum purchase with principal 100,000.
- Break-even rule: lump-sum market value ≥ initial principal; DCA total market value ≥ cumulative invested principal (floating profit ≥ 0).
- Metrics: absolute break-even time is the first trading/natural day floating loss turns positive compared with same-day lump-sum; longest underwater time is consecutive loss days; deepest floating-loss coordinates are recorded.
- Scenario A buys at historical tops: US 2021-12 pre-rate-hike bear top or early-2000 dot-com top; A-share dividend 2015-06 crash top or 2018-01. Scenario B buys into long bottoms: A-share 2011-2014 and US 2000-2003 real windows.
- Expected results: systematic DCA shortens break-even by over 50% and reduces max floating loss by over 30% versus lump-sum; plan review scored 84/100 with no P0; user confirmed all recommended defaults and the US bottoming window.

## Implementation And Data
- Added `backtest_break_even.py`; `backtest.py` registered `--mode break-even` (+2 lines); HTML break-even rendering/atomic refresh added to `backtest_html.py` was reverted.
- Final output is only `output/backtest/break_even.md` (10 scenario × index cases, 141 lines); the command exited 0.
- Data sources: FRED NASDAQ100 from 1986 (covers the 2000 top and 2000-2003 bottom), FRED S&P500 to 2016, akshare from 2004; original config clipping to 2010/2013 was replaced with longer-timeout fetching and caching.
- Bug1: `simulate()` line 199 `if amount <= 0: continue` made lump-sum skip every day after the first and produce only one point; fixed to record holding market value daily.
- Bug2: `compute_metrics()` lines 229-232 used "first profit>0" and produced NDX "break-even 1 day / underwater 813 days"; changed to require underwater before recovery, record never-underwater as 0 days, and update the Markdown footnote and docstring. After the fix, NDX lump-sum had real max floating loss -82.8% and 2456 underwater days, with no distorted break-even day; narrow assertions passed (3 points, be_days=2, worst<0, never underwater=0).

## Requirement Change And Revert
- On 2026-12-06 the user changed the requirement to Markdown-only output without HTML; the frontend validation gate was canceled; correct command is `python backtest.py --mode break-even` with no `--no-refresh-panel`.
- HTML revert: restored the 129-line BREAK_EVEN injection in `backtest_html.py`; removed `build_html_tables()`, the panel injection block, `--no-panel`, and unused imports from `backtest_break_even.py`; cleaned residual BREAK_EVEN panel content to zero.
- The user chose "rerun HTML, commit only": `--mode trade` rebuilt a clean panel instead of manual cleanup, with a local commit and no push; earlier agent-browser validation of break-even rendering was canceled by the requirement change.

## Validation, Commit, And Handoff
- Local commit `07fe0b7` contains only `backtest.py` (+2) and new `backtest_break_even.py`; `_review.json` and `docs/backtest_validation.md` were not task artifacts and remained in the workspace.
- py_compile passed for three files before and after changes; the full test suite was not run because the repository had no break-even tests, only narrow compile and assertions.
- Original handoff: `D:/plan/fund/HANDOFF-CHAIN-fund-break-even-extreme-hop1-20261206-0943.md`, hop 1/10, next `schedule-b1ddd12c`; the handoff chain terminated.


<!-- MEMORY_FIELDS
{
  "category": "项目",
  "name": "backtest_break_even_test",
  "source_extraction_id": "2cc94bbe46c74f3798472ace074812e9",
  "peer_id": "github.com-tyvt-fund",
  "version": 4,
  "memory_type": "entities"
}
-->