# Fund Backtest Repository（记录）
D:\repository\fund is a fund backtest and ablation repository whose HTML report shows the "触发-非触发后续差" metric with a valid count.

## Layout
- Root D:\repository\fund contains __pycache__, cache, config, data, output, scripts, tests, web.
- The UI text '触发-非触发后续差 ...（有效N次）' is rendered in output\backtest\trade_inception_present.html:1069.
- HTML state fwdGap6m: null and fwdValidCount: 0 are initialized at line 906.

## Metric computation
- HTML line 1006 sets result.fwdValidCount = trigCnt + nonCnt.
- HTML line 1007 sets fwdGap6m = trigSum/trigCnt - nonSum/nonCnt only if trigCnt && nonCnt are both non-zero.
- Python implementations: scripts\ablation_b_gate.py _trigger_gap (lines 68-88) using is_buy_signal_row; scripts\ablation_cyb_dual.py _trigger_gap (253-299) and scripts\sensitivity_cyb_dual.py _trigger_gap (170-209).
- Forward return uses LOOKAHEAD = 20 trading days (ablation_b_gate.py:32): fwd = close.shift(-LOOKAHEAD)/close - 1.

## Why values are missing
- fwdGap6m is null when fwdValidCount > 0 but either trigCnt == 0 or nonCnt == 0, because line 1007 requires both groups.
- Python _trigger_gap returns None when panel is None/empty or lacks "close", when panel retrieval raises, or when the trigger or non-trigger forward-return series is empty.
- On 2026-12-09 the user observed "有效99次" (fwdValidCount 99) while most gap values were empty and asked why.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "project",
  "name": "fund_backtest",
  "source_extraction_id": "0a8f3d2e87e84f2399c8f7c4cb62cb67",
  "version": 1,
  "memory_type": "entities"
}
-->