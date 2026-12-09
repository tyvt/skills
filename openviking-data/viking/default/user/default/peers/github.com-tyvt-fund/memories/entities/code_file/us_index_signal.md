# us_index_signal.py
us_index_signal.py is the fund repository signal module that renders US index DCA buy-amount fields during signal evaluation.

## Context
- Observed on 2026-12-09 in `D:\repository\fund\us_index_signal.py`.

## Buy Amount Fields
- At line 138, the module sets `amount = config.US_DAILY_DCA_AMOUNT`.
- At line 143, it builds `buy_line` with the literal template `当前定投：每交易日买入 {amount:.0f} 元`.
- At lines 169-171, it assigns `amount` to `signal_eval["buy_amount"]`, `signal_eval["buy_amount_base"]`, and `signal_eval["buy_amount_effective"]`.
- At line 172, it builds `signal_eval["buy_amount_line"]` with the literal template `买入金额: **{amount:.0f} 元**`.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "code_file",
  "name": "us_index_signal",
  "source_extraction_id": "118a0bb571aa42f8b55f5205966291e0",
  "version": 1,
  "memory_type": "entities"
}
-->