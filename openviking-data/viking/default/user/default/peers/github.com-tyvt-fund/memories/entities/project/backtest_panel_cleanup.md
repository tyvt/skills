# Backtest Panel Copy Cleanup
The investment-push project completed a backtest-panel copy cleanup on 2026-12-04 and committed it locally.

## Changes
- The user asked to fix redundant and incorrect copy; the confirmed scope was the title, header, amount line, and generated artifact synchronization.
- `backtest_html.py:156` removed the developer term "(linked to toolbar index)" from the title.
- `backtest_html.py:649-653` simplified the header: the title kept only the main title, the meta kept only the config line, index/period/stats duplicated by the chart were removed, and `buildStatsText` was retained for chart use.
- `backtest_html.py:860-863` simplified the amount line by removing "same-day +X%" and "buy more as it falls" wording, outputting "baseline 50 yuan × 0.91 = 46 yuan".
- The generated `output/backtest/trade_inception_present.html` was synchronized, changing "about 60s refresh" to "refresh quotes every 5s during trading hours"; source `:158` and timer `:997` were already 5s, so the artifact had been stale.

## Validation
- `python -m py_compile` passed; 13 grep assertions passed for new strings, removed old strings, and retained `buildStatsText`.
- agent-browser opened the page and captured a screenshot, confirming all four display positions; the user confirmed validation.
- Evidence screenshot path: `C:/Users/Administrator/AppData/Local/Temp/fund-advice-text-20261204-145135.png`.

## Commit And Artifacts
- Local commit `5b85b6c` was "style(backtest): simplify panel header and advice copy and fix refresh wording"; per the user's choice it was not pushed.
- Because `output/` is gitignored, generated artifact changes were not committed; source changes take effect on the next backtest regeneration, and the artifact was synchronized for immediate viewing.
- Remote fetch failed because the network was unreachable; this did not affect the local commit.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "project",
  "name": "backtest_panel_cleanup",
  "source_extraction_id": "54a512b53e8b4877933a468176d71384",
  "version": 3,
  "memory_type": "entities"
}
-->