# Summary
The user updated cyb_signal.py so evaluate_cyb_signal imports format_drawdown_pct, computes the current drawdown from snapshot.get("pct_below_high"), and displays it with the strict >20%→2x and >30%→3x ladder in the 回撤加码 criterion, while keeping the criterion display-only and not affecting score or buy decisions.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=github.com-tyvt-fund]**: ...show_if_buy=True,
                 mark_passed=_dd_mult > 1,
diff --git a/cyb_signal.py b/cyb_signal.py
index a32ad8f..0931931 100644
--- a/cyb_signal.py
+++ b/cyb_signal.py
@@ -217,15 +217,18 @@ def evaluate_cyb_signal(snapshot):
     score = sum(1 for c in criteria if c["passed"])
     # 回撤加码仅展示，不参与评分/买入判定；双创阶梯 >20%→2倍、>30%→3倍
     if snapshot.get("code") in ("399006", "000688"):
-        from valuation_trend_sell import drawdown_amount_multiplier
-
-        _dd_mult = drawdown_amount_multiplier(
-            snapshot.get("pct_below_high"), snapshot.get("code")
+        from valuation_trend_sell import (
+            drawdown_amount_multiplier,
+            format_drawdown_pct,
         )
+
+        _dd_pct = snapshot.get("pct_below_high")
+        _dd_mult = drawdown_amount_multiplier(_dd_pct, snapshot.get("code"))
         criteria.append(
             make_criterion(
                 "回撤加码",
                 True,
+                f"当前回撤 {format_drawdown_pct(_dd_pct)}；"
                 f">20%→2倍、>30%→3倍（严格大于）；当前 {_dd_mult:g}倍",...

<!-- MEMORY_FIELDS
{
  "event_name": "cyb_drawdown_display",
  "goal": "Show CYB drawdown details",
  "summary": "The user updated cyb_signal.py so evaluate_cyb_signal imports format_drawdown_pct, computes the current drawdown from snapshot.get(\"pct_below_high\"), and displays it with the strict >20%→2x and >30%→3x ladder in the 回撤加码 criterion, while keeping the criterion display-only and not affecting score or buy decisions.",
  "ranges": "12-20",
  "source_extraction_id": "42db7610edd342a5af5a64e949be2d73",
  "version": 1,
  "memory_type": "events"
}
-->