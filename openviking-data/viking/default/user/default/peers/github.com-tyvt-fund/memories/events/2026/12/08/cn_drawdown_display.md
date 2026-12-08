# Summary
The user updated cn_broad_signal.py so evaluate_cn_broad_buy imports format_drawdown_pct, computes the current drawdown from snapshot.get("pct_below_high"), and displays it with the strict >20%→2x and >30%→3x ladder in the 回撤加码 criterion, while keeping the criterion display-only and not affecting score or buy decisions.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
 cn_broad_signal.py      | 11 +++++++----
 cyb_signal.py           | 11 +++++++----
 export_advice_sqlite.py |  7 ++++++-
 valuation_trend_sell.py | 11 +++++++++++
 4 files changed, 31 insertions(+), 9 deletions(-)
=====DIFF=====
diff --git a/cn_broad_signal.py b/cn_broad_signal.py
index 9a8fe0b..ed596f6 100644
--- a/cn_broad_signal.py
+++ b/cn_broad_signal.py
@@ -277,15 +277,18 @@ def evaluate_cn_broad_buy(snapshot, *, buy_only=False):
     # 回撤加码仅展示，不参与评分/买入判定；双创阶梯 >20%→2倍、>30%→3倍。
     # 插在 total 计算之后，避免改变 need/base_buy/is_buy。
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
         applicable.append(
             make_criterion(
                 "回撤加码",
                 True,
+                f"当前回撤 {format_drawdown_pct(_dd_pct)}；"
                 f">20%→2倍、>30%→3倍（严格大于）；当前 {_dd_mult:g}倍",...

<!-- MEMORY_FIELDS
{
  "event_name": "cn_drawdown_display",
  "goal": "Show CN drawdown details",
  "summary": "The user updated cn_broad_signal.py so evaluate_cn_broad_buy imports format_drawdown_pct, computes the current drawdown from snapshot.get(\"pct_below_high\"), and displays it with the strict >20%→2x and >30%→3x ladder in the 回撤加码 criterion, while keeping the criterion display-only and not affecting score or buy decisions.",
  "ranges": "0-11",
  "source_extraction_id": "42db7610edd342a5af5a64e949be2d73",
  "version": 1,
  "memory_type": "events"
}
-->