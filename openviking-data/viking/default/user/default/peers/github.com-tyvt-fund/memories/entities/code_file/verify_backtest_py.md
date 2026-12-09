# _verify_html_vs_backtest.py
_verify_html_vs_backtest.py is a fund repository verification script for comparing generated HTML backtest data with canonical backtest results.

## Purpose
- Path: `D:\repository\fund\_verify_html_vs_backtest.py`.
- It was planned to extract embedded `ALL_DATA` from the generated HTML, aggregate per index, and compare buy count, sell count, and total investment with the backtest report.
- It supports checking that rendered HTML data matches the backtest output rather than recomputing the strategy.

## Scope
- The comparison targets client-side stats consistency and JS/Python metric-definition alignment.
- It focuses on trade-stat fields rather than UI styling or chart rendering.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "code_file",
  "name": "verify_backtest_py",
  "source_extraction_id": "b718d6547ba340e4a87f1e0a5d425824",
  "version": 1,
  "memory_type": "entities"
}
-->