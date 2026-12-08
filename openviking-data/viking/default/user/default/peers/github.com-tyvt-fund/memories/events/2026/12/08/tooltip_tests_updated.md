# Summary
On 2026-12-08, `tests/test_backtest_html.py` was updated to import `build_advice_by_date`, rename the old hop1 test so it would not be collected, and append new date-based and HTML-hook assertions after an initial edit failed because reversible escapes did not match the on-disk text.
# 2026-12-08 (Tuesday) ChatLog:
**assistant [peer=github.com-tyvt-fund]**: 现在改测试。先读测试文件头部与辅助函数，再替换末尾 hop1 断言。
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom=D:\repository\fund; cwdSource=workingDirectory.]
=== FILE: D:\repository\fund\tests\test_backtest_html.py (Lines 1-26 of 376) ===
[Notice: revision=4440f80c76ff46d8b580872af509ea89c7d160a4ca50c2d831ebc50c05e151d9; bytes=14944.]
1 | """backtest_html 当日建议区块与刷新逻辑单测。"""
2 |
3 | import calendar
4 | import json
5 | import os
6 | import re
7 | import shutil
8 | import subprocess
9 | from datetime import datetime, timezone
10 |
11 | import pandas as pd
12 | import pytest
13 |
14 | from backtest_html import (
15 |     DAILY_ADVICE_END,
16 |     DAILY_ADVICE_START,
17 |     _advice_change_and_amount,
18 |     _parse_conditions,
19 |     _table_to_series,
20 |     _write_block,
21 |     build_advice_by_code,
22 |     render_backtest_html,
23 |     render_daily_advice_block,
24 | )
25 |
26 |
[Notice: 26 items displayed; complete=false; TruncatedBy: worker-limit; nextOffset=27; omitted=350; matched=376; failed=0.]
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom=D:\repository\fund; cwdSource=workingDirectory.]
=== FILE: D:\repository\fund\tests\test_backtest_html.py (Lines 26-41 of 376) ===
[Notice: revision=4440f80c76ff46d8b580872af509ea89c7d160a4ca50c2d831ebc50c05e151d9; bytes=14944.]
26 |
27 | def test_build_advice_by_code_parses_realtime():
28 |     section = {
29 |         "code": "399006",
30 |         "name": "创业板指",
31 |         "signal_short": "买入",
32 |         "text": "\\n实时 2,292.20 -1.20% 093000",
33 |     }
34 |     by = build_advice_by_code([section])
35 |     assert "399006" in by
36 |     assert by["399006"]["signal"] == "买入"
37 |     assert by["399006"]["tencentSymbol"] == "sz399006"
38 |     assert by["399006"]["amount"] == 56
39 |
40 |
41 | def test_advice_amount_and_multiplier():
[Notice: 1 rendered line(s) use reversible escapes; ops_edit_file matches oldText as raw bytes first, then as this displayed form decoded.]
[Notice: 16 items displayed; complete=false; TruncatedBy: worker-limit; nextOffset=42; omitted=335; matched=376; failed=0.]
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom=D:\repository\fund; cwdSource=workingDirectory.]
[Notice: scanComplete=true; pageComplete=true; scannedFiles=1; skippedFiles=0; skipReasons={}; matchedObserved=1; matchedTotal=1.]
D:\repository\fund\tests\test_backtest_html.py:307 | def _daily_frame(closes):
D:\repository\fund\tests\test_backtest_html.py:308 |     """构造逐日表：closes 为收盘价列表，日期按自然日递增。"""
D:\repository\fund\tests\test_backtest_html.py:309 |     from datetime import date, timedelta
D:\repository\fund\tests\test_backtest_html.py:310 |
D:\repository\fund\tests\test_backtest_html.py:311 |     base = date(2020, 1, 1)
D:\repository\fund\tests\test_backtest_html.py:312 |     return pd.DataFrame({
D:\repository\fund\tests\test_backtest_html.py:313 |         "date": [(base + timedelta(days=i)).isoformat() for i in range(len(closes))],
D:\repository\fund\tests\test_backtest_html.py:314 |         "close": closes,
D:\repository\fund\tests\test_backtest_html.py:315 |         "buy": [""] * len(closes),
D:\repository\fund\tests\test_backtest_html.py:316 |         "sell": [""] * len(closes),
D:\repository\fund\tests\test_backtest_html.py:317 |     })
D:\repository\fund\tests\test_backtest_html.py:318 |
D:\repository\fund\tests\test_backtest_html.py:319 |
D:\repository\fund\tests\test_backtest_html.py:320 | def test_table_to_series_ma200_values():
D:\repository\fund\tests\test_backtest_html.py:321 |     """ma200 与 closes 等长；前 199 日为 None；第 200 项为前 200 日均值。"""
[Notice: 1 item displayed; complete=true; TruncatedBy: none; nextOffset=1; omitted=0; total=1; failed=0.]
**assistant [peer=github.com-tyvt-fund]**: 全部事实就绪。改测试：import 增加新函数、替换末尾 hop1 测试为 build_advice_by_date 断言 + 新 HTML hook 断言。
**user [peer=github.com-tyvt-fund]**: The file D:\repository\fund\tests\test_backtest_html.py has been updated successfully.
**user [peer=github.com-tyvt-fund]**: Error: [edit-preflight:BLOCKED] old_string 不在 D:/repository/fund/tests/test_backtest_html.py 的盘上真实内容中——该次 edit 必然触发 FS_EDIT_NOT_FOUND。先 grep -n "<关键片段>" D:/repository/fund/tests/test_backtest_html.py 取行号，再 read offset/limit 局部读真实内容，用真实文本作 old_string（脱敏行须取盘上真值，勿按掩码猜）
**assistant [peer=github.com-tyvt-fund]**: edit 因可逆转义行未匹配。改用更稳策略：重命名旧测试函数使其不被收集，再追加新测试。
**user [peer=github.com-tyvt-fund]**: The file D:\repository\fund\tests\test_backtest_html.py has been updated successfully.
**assistant [peer=github.com-tyvt-fund]**: 现在在文件末尾追加新的测试函数（含 Hop1 断言替换 + 新函数单测）。
**user [peer=github.com-tyvt-fund]**: The file D:\repository\fund\tests\test_backtest_html.py has been updated successfully.

<!-- MEMORY_FIELDS
{
  "event_name": "tooltip_tests_updated",
  "goal": "Update backtest HTML tests",
  "summary": "On 2026-12-08, `tests/test_backtest_html.py` was updated to import `build_advice_by_date`, rename the old hop1 test so it would not be collected, and append new date-based and HTML-hook assertions after an initial edit failed because reversible escapes did not match the on-disk text.",
  "ranges": "10-49",
  "source_extraction_id": "d617b639fad84382a516af21d0e9c9c4",
  "version": 1,
  "memory_type": "events"
}
-->