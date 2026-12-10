# 摘要
# us_index_signal.py
The `us_index_signal.py` module is the fund repository signal module that renders US index DCA buy-amount fields during signal evaluation.

## Context
- Observed on 2026-12-09 in `D:\repository\fund\us_index_signal.py`.

## Buy Amount Fields
- At line 138, the module sets `amount = config.US_DAILY_DCA_AMOUNT`.
- At line 143, it builds `buy_line` with the literal template `??ǰ??Ͷ?????????? {amount:.0f} ?Ԫ`.
- At lines 169-171, it assigns `amount` to `signal_eval["buy_amount"]`, `signal_eval["buy_amount_base"]`, and `signal_eval["buy_amount_effective"]`.
- At line 172, it builds `signal_eval["buy_amount_line"]` with the literal template `??????: **{amount:.0f} ?Ԫ**`.


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "category": "python_module",
  "name": "us_index_signal",
  "source_extraction_id": "32acfde10f4e4158a02727513d967dac",
  "version": 1,
  "memory_type": "entities"
}
-->