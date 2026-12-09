# Summary
In config/cyb.py, the CYB_SELL_EXTREME_ENABLED default was changed from True to False for 399006: an 8-endpoint sensitivity backtest found 'no sell' better in 6 of 8 cases (75%) and valuation-extreme sell points hurt returns. After disabling, trading falls back to the cyb_signal.py:87 trailing(0.15/0.50/90) stop; CYB_SELL_ENABLED stays True and must not be turned off entirely. 000688 uses the cn_broad branch and is unaffected; the old behavior can be restored with CYB_SELL_EXTREME_ENABLED=1.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=github.com-tyvt-fund]**: ...CYB_SELL_ENABLED = _env_bool("CYB_SELL_ENABLED", True)
-# 双层极值止盈：默认启用并替代旧移动止盈；关闭时回退旧移动止盈。
-CYB_SELL_EXTREME_ENABLED = _env_bool("CYB_SELL_EXTREME_ENABLED", True)
+# 双层极值止盈：399006 默认关闭。8 终点敏感性回测中「不卖」更优 6/8 次（75%），
+# 估值极值卖点拖累收益；关闭后回退 cyb_signal.py:87 的 trailing(0.15/0.50/90) 兜底，
+# 故 CYB_SELL_ENABLED 保持 True，不得一刀切关闭整个卖出。000688 走 cn_broad 分支，不受此键影响。
+# 如需恢复旧行为：CYB_SELL_EXTREME_ENABLED=1。
+CYB_SELL_EXTREME_ENABLED = _env_bool("CYB_SELL_EXTREME_ENABLED", False)
 CYB_SELL_EXTREME_PE_SPLIT_PCT = _env_float("CYB_SELL_EXTREME_PE_SPLIT_PCT", 85.0)
 CYB_SELL_EXTREME_PE_CLEAR_PCT = _env_float("CYB_SELL_EXTREME_PE_CLEAR_PCT", 95.0)
 CYB_SELL_EXTREME_GAIN_MIN_PCT = _env_float("CYB_SELL_EXTREME_GAIN_MIN_PCT", 0.50)
=== submodule? ===

[exit code: 0]

<!-- MEMORY_FIELDS
{
  "event_name": "extreme_sell_disabled",
  "goal": "disable extreme take-profit",
  "summary": "In config/cyb.py, the CYB_SELL_EXTREME_ENABLED default was changed from True to False for 399006: an 8-endpoint sensitivity backtest found 'no sell' better in 6 of 8 cases (75%) and valuation-extreme sell points hurt returns. After disabling, trading falls back to the cyb_signal.py:87 trailing(0.15/0.50/90) stop; CYB_SELL_ENABLED stays True and must not be turned off entirely. 000688 uses the cn_broad branch and is unaffected; the old behavior can be restored with CYB_SELL_EXTREME_ENABLED=1.",
  "ranges": "10-14",
  "source_extraction_id": "6ed9526a8b53438eb0d0ed00e6c6cbdc",
  "version": 1,
  "memory_type": "events"
}
-->