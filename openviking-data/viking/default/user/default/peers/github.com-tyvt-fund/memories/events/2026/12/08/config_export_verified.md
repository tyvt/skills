# Summary
On 2026-12-08, scans showed DIVIDEND_B_GATE_INDEX_CODES defined in config/dividend.py and config/__init__.py wildcard-importing config.dividend, so importing it from config was feasible; config/buy_amount.py's get_addon_ladder("399006") was identified as double-innovation usage and unaffected.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=github.com-tyvt-fund]**: ...scannedFiles=26; skippedFiles=13; skipReasons={"pattern":13}; matchedObserved=7; matchedTotal=7.]
D:\repository\fund\config\buy_amount.py:231 |     from config import get_addon_ladder
D:\repository\fund\config\buy_amount.py:233 |     if get_addon_ladder("399006"):
D:\repository\fund\config\dividend.py:193 | DIVIDEND_B_GATE_INDEX_CODES = ("H30269", "000922", "930955")
D:\repository\fund\config\dividend.py:218 | def get_dividend_addon_ladder(index_code):
D:\repository\fund\config\dividend.py:223 | def get_addon_ladder(index_code):
D:\repository\fund\config\dividend.py:238 |         index_code not in DIVIDEND_B_GATE_INDEX_CODES
D:\repository\fund\config\dividend.py:243 |     ladder = get_dividend_addon_ladder(index_code)
[Notice: 7 items displayed; complete=true; TruncatedBy: none; nextOffset=7; omitted=0; total=7; failed=0.]
**assistant [peer=github.com-tyvt-fund]**: `DIVIDEND_B_GATE_INDEX_CODES` 未在 grep 中命中导出，需确认 config 的导出机制（步骤 3 依赖）。另外发现 `config/buy_amount.py:231-233` 用 `get_addon_ladder("399006")`（双创，保留，不受影响）。读 `__init__.py` 导出方式：
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom=D:\repository\fund; cwdSource=workingDirectory.]
[Notice: scanComplete=true; pageComplete=true; scannedFiles=1; skippedFiles=0; skipReasons={}; matchedObserved=12; matchedTotal=12.]
D:\repository\fund\config\__init__.py:3 | from config.paths import *  # noqa: F403
D:\repository\fund\config\__init__.py:4 | from config.env import *  # noqa: F403
D:\repository\fund\config\__init__.py:5 | from config.indices import *  # noqa: F403
D:\repository\fund\config\__init__.py:6 | from config.price_position import *  # noqa: F403
D:\repository\fund\config\__init__.py:7 | from config.buy_amount import *  # noqa: F403
D:\repository\fund\config\__init__.py:8 | from config.dividend import *  # noqa: F403
D:\repository\fund\config\__init__.py:9 | from config.cn_broad import *  # noqa: F403
D:\repository\fund\config\__init__.py:10 | from config.cyb import *  # noqa: F403
D:\repository\fund\config\__init__.py:11 | from config.us import *  # noqa: F403
D:\repository\fund\config\__init__.py:12 | from config.signal import *  # noqa: F403
D:\repository\fund\config\__init__.py:13 | from config.backtest_risk import *  # noqa: F403
D:\repository\fund\config\__init__.py:14 | from config.network import *  # noqa: F403
[Notice: 12 items displayed; complete=true; TruncatedBy: none; nextOffset=12; omitted=0; total=12; failed=0.]
**assistant [peer=github.com-tyvt-fund]**: `from config.dividend import *` 使得 `DIVIDEND_B_GATE_INDEX_CODES` 可直接 `from config import` 使用，步骤 3 方案可行。开始实施——先改 config/dividend.py（步骤 1-2）与 valuation_trend_sell.py（步骤 3）：

<!-- MEMORY_FIELDS
{
  "event_name": "config_export_verified",
  "goal": "Verify config symbol exports",
  "summary": "On 2026-12-08, scans showed DIVIDEND_B_GATE_INDEX_CODES defined in config/dividend.py and config/__init__.py wildcard-importing config.dividend, so importing it from config was feasible; config/buy_amount.py's get_addon_ladder(\"399006\") was identified as double-innovation usage and unaffected.",
  "ranges": "34-52",
  "source_extraction_id": "fe8ff82b5a434aa3b452992939577bcc",
  "version": 1,
  "memory_type": "events"
}
-->