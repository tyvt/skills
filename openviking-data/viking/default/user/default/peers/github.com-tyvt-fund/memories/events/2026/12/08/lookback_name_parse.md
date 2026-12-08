# Summary
The user updated export_advice_sqlite.py to import re and parse the lookback N from condition names matching 近N日低点, using that parsed value before the snapshot low_lookback_days or 90 fallback so old panels or caches cannot make details show inconsistent 90-day wording.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=github.com-tyvt-fund]**: ...show_if_buy=True,
                 mark_passed=_dd_mult > 1,
diff --git a/export_advice_sqlite.py b/export_advice_sqlite.py
index 9746126..b7aa4fe 100644
--- a/export_advice_sqlite.py
+++ b/export_advice_sqlite.py
@@ -14,6 +14,7 @@ from __future__ import annotations

 import json
 import os
+import re
 import shutil
 import sqlite3
 import sys
@@ -110,9 +111,13 @@ def _recompute_meta(section: dict, condition: dict) -> dict | None:
     sn = section.get("snapshot") or {}
     cfg_meta = None
     if name.endswith("日低点"):
+        # 条件名「近N日低点」由信号侧按 config 生成，是权威口径；快照字段可能缺失
+        # （旧面板/缓存），此时不能兜底成 90，否则前端详情会拼出「近90日低」与名字冲突。
+        m = re.match(r"近(\d+)日低点$", name)
+        name_lb = int(m.group(1)) if m else None
         cfg_meta = {
             "kind": "low",
-            "lookback": int(sn.get("low_lookback_days") or 90),
+            "lookback": name_lb or int(sn.get("low_lookback_days") or 90),
             "low": _num(sn.get("lookback_low_price")),
         }...

<!-- MEMORY_FIELDS
{
  "event_name": "lookback_name_parse",
  "goal": "Parse low-point lookback",
  "summary": "The user updated export_advice_sqlite.py to import re and parse the lookback N from condition names matching 近N日低点, using that parsed value before the snapshot low_lookback_days or 90 fallback so old panels or caches cannot make details show inconsistent 90-day wording.",
  "ranges": "21-29",
  "source_extraction_id": "42db7610edd342a5af5a64e949be2d73",
  "version": 1,
  "memory_type": "events"
}
-->