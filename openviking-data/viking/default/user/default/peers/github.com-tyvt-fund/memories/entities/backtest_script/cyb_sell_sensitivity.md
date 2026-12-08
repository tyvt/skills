# ablation_cyb_sell_sensitivity.py
This script compares selling with buy-only behavior across multiple backtest endpoints to test whether the sell conclusion is affected by endpoint bias.

## Description
- The script is located at D:\repository\fund\scripts\ablation_cyb_sell_sensitivity.py.
- It targets index codes 399006 and 000688.
- It compares the cases `with_sell` and `no_sell`.
- The stated motivation is that a single-endpoint backtest to latest found no-selling had higher XIRR, while the dual-innovation market was high in 2026-12, so endpoint bias was suspected.

## Backtest Setup
- Default endpoints are 2019-12-31, 2020-12-31, 2021-12-31, 2022-12-31, 2023-12-31, 2024-12-31, 2025-12-31, and latest.
- The `with_sell` case keeps valuation extreme selling and trailing take-profit enabled.
- The `no_sell` case disables all selling by setting CYB_SELL_ENABLED, CYB_SELL_EXTREME_ENABLED, and CN_BROAD_000688_SELL_EXTREME_ENABLED to 0.
- Each case runs in a separate worker subprocess and writes a JSON payload.

## Outputs
- Metrics include buy_count, sell_count, xirr_pct, max_drawdown_pct, annualized_return_pct, and return_pct.
- The report is written to output/ablation/cyb_dual_sell_sensitivity.md.
- The report counts how often no-selling has higher XIRR across valid endpoints and lists endpoints with NaN XIRR as invalid.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "backtest_script",
  "name": "cyb_sell_sensitivity",
  "source_extraction_id": "869d37ae4c644e6f87c8216ddaac6190",
  "version": 1,
  "memory_type": "entities"
}
-->