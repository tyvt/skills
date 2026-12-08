# Summary
On 2026-12-08, full-repository scans found six matches for dividend ladder and drawdown-related symbols and eleven matches for the Chinese drawdown add-on label; the scan was complete with no omitted or failed matches, drawdownMult had no calls, and double-innovation display lines were identified for retention.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom=D:\repository\fund; cwdSource=workingDirectory.]
[Notice: scanComplete=true; pageComplete=true; scannedFiles=196; skippedFiles=154; skipReasons={"excluded":3,"pattern":153}; matchedObserved=6; matchedTotal=6.]
D:\repository\fund\backtest_break_even.py:27 | LOW_BUY_TRIGGER = 0.05
D:\repository\fund\backtest_break_even.py:29 | LOW_BUY_SENSITIVITY = 6.0
D:\repository\fund\backtest_break_even.py:186 |     boost = drawdown.where(drawdown >= LOW_BUY_TRIGGER, 0.0)
D:\repository\fund\backtest_break_even.py:187 |     weights = 1.0 + LOW_BUY_SENSITIVITY * boost
D:\repository\fund\export_advice_sqlite.py:54 |         get_dividend_addon_ladder,
D:\repository\fund\export_advice_sqlite.py:76 |                 [_num(t), _num(m)] for t, m in (get_dividend_addon_ladder(code) or [])
[Notice: 6 items displayed; complete=true; TruncatedBy: none; nextOffset=6; omitted=0; total=6; failed=0.]
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom=D:\repository\fund; cwdSource=workingDirectory.]
[Notice: scanComplete=true; pageComplete=true; scannedFiles=196; skippedFiles=152; skipReasons={"excluded":3,"pattern":151}; matchedObserved=11; matchedTotal=11.]
D:\repository\fund\README.md:385 | > **红利三指数买入端参数敏感性测试完成，锁定 10% 价格闸门，其余参数保持默认。** 详细结论见 `output/ablation/sensitivity_report.md`：四个维度中只有「价格位置闸门」和（仅对 H30269 的）「利差分位下限」是有效旋钮，PE 分位与回撤加码阶梯基本冗余；000922 价格闸门绝不可放宽到 8% 以下（回撤将恶化至 −35% 以上）。
D:\repository\fund\cn_broad_signal.py:277 |     # 回撤加码仅展示，不参与评分/买入判定；双创阶梯 >20%→2倍、>30%→3倍。
D:\repository\fund\cn_broad_signal.py:289 |                 "回撤加码",
D:\repository\fund\core.py:115 |                 "回撤加码",
D:\repository\fund\core.py:117 |                 f"{gate['ladder_text']}；当前 {dd_mult:g}倍",
D:\repository\fund\cyb_signal.py:218 |     # 回撤加码仅展示，不参与评分/买入判定；双创阶梯 >20%→2倍、>30%→3倍
D:\repository\fund\cyb_signal.py:229 |                 "回撤加码",
D:\repository\fund\export_advice_sqlite.py:5 | - 静态条件（利差分位/PE分位/大盘PE分位/PEG/回撤加码）由 Python 同步脚本在
D:\repository\fund\export_advice_sqlite.py:74 |             "ladder_text": gate.get("ladder_text"),
D:\repository\fund\export_advice_sqlite.py:88 |     # 双创回撤加码阶梯下发前端，供实时金额重算按同一口径乘倍数
D:\repository\fund\valuation_trend_sell.py:36 |     """252 日高点回撤加码倍数。
[Notice: 11 items displayed; complete=true; TruncatedBy: none; nextOffset=11; omitted=0; total=11; failed=0.]
**assistant [peer=github.com-tyvt-fund]**: 全仓扫描完成，与计划锚点一致、无遗漏引用：删除符号仅涉及已列锚点；`cn_broad_signal.py:289`/`cyb_signal.py:229` 的「回撤加码」展示行属双创，按你的选择保留；`drawdownMult` 确认全仓无调用。

计划审核通过（86/100，P0=0），基线 54 passed。请确认终稿：

<!-- MEMORY_FIELDS
{
  "event_name": "reference_scan_completed",
  "goal": "Record reference scan outcome",
  "summary": "On 2026-12-08, full-repository scans found six matches for dividend ladder and drawdown-related symbols and eleven matches for the Chinese drawdown add-on label; the scan was complete with no omitted or failed matches, drawdownMult had no calls, and double-innovation display lines were identified for retention.",
  "ranges": "11-29",
  "source_extraction_id": "fe8ff82b5a434aa3b452992939577bcc",
  "version": 1,
  "memory_type": "events"
}
-->