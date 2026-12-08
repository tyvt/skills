# Summary
The user added format_drawdown_pct to valuation_trend_sell.py to format 0-1 decimal drawdowns from the 252-day high as one-decimal percentages, returning — for None, missing, nonnumeric, NaN, infinite, negative, or out-of-range values, for display only rather than decisions.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=github.com-tyvt-fund]**: ...elif name.endswith("日高点"):
diff --git a/valuation_trend_sell.py b/valuation_trend_sell.py
index e5d07f7..f09da67 100644
--- a/valuation_trend_sell.py
+++ b/valuation_trend_sell.py
@@ -21,6 +21,17 @@ def _num(value):
     return number

+def format_drawdown_pct(pct_below_high):
+    """把 0-1 小数的 252 日高点回撤格式化为展示百分比。
+
+    None/缺字段/非数值/NaN/inf/超范围统一显示「—」，仅供详情展示，不参与判定。
+    """
+    value = _num(pct_below_high)
+    if value is None or not math.isfinite(value) or value < 0 or value > 1:
+        return "—"
+    return f"{value * 100:.1f}%"
+
+...

<!-- MEMORY_FIELDS
{
  "event_name": "drawdown_formatter_added",
  "goal": "Format drawdown percentages",
  "summary": "The user added format_drawdown_pct to valuation_trend_sell.py to format 0-1 decimal drawdowns from the 252-day high as one-decimal percentages, returning — for None, missing, nonnumeric, NaN, infinite, negative, or out-of-range values, for display only rather than decisions.",
  "ranges": "30-34",
  "source_extraction_id": "42db7610edd342a5af5a64e949be2d73",
  "version": 1,
  "memory_type": "events"
}
-->