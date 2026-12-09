# Summary
On 2026-12-09, validation confirmed the HTML embedded ALL_DATA matched the Markdown trade statistics for all seven indices; NDX remained 1006 buys/0 sells and 50,300 invested, SPX remained 824 buys/0 sells and 41,200 invested, and the other five index values were unchanged. The generated outputs were gitignored, and only buy_amount_config.py was an actual repository change.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom=D:\repository\fund; cwdSource=workingDirectory.]
[Notice: scanComplete=true; pageComplete=true; scannedFiles=1; skippedFiles=0; skipReasons={}; matchedObserved=14; matchedTotal=14.]
D:\repository\fund\output\backtest\trade_inception_present.md:5 | > 每次买入金额：固定基准金额 + 涨跌缩放（敏感度 10，0.5–2×） + 双创回撤加码（近252日高点回撤>20%→2倍、>30%→3倍，严格大于）：000688 **50**；000922 **50**；399006 **50**；930955 **50**；H30269 **50**；NDX **50**；SPX **50**
D:\repository\fund\output\backtest\trade_inception_present.md:19 | | 纳斯达克100 | NDX | — | Fwd PE≤87% | — | ≤68% | 移动止盈+估值 |
D:\repository\fund\output\backtest\trade_inception_present.md:20 | | 标普500 | SPX | — | Fwd PE≤87% | — | ≤68% | 移动止盈+估值 |
D:\repository\fund\output\backtest\trade_inception_present.md:26 | > 固定基准金额 + 涨跌缩放（敏感度 10，0.5–2×） + 双创回撤加码（近252日高点回撤>20%→2倍、>30%→3倍，严格大于）：000688 **50**；000922 **50**；399006 **50**；930955 **50**；H30269 **50**；NDX **50**；SPX **50**
D:\repository\fund\output\backtest\trade_inception_present.md:35 | | NDX | 50 |
D:\repository\fund\output\backtest\trade_inception_present.md:36 | | SPX | 50 |
D:\repository\fund\output\backtest\trade_inception_present.md:40 | ## 交易统计
D:\repository\fund\output\backtest\trade_inception_present.md:42 | | 指数 | 代码 | 策略 | 买入次 | 卖出次 | 总投入 | 备注 |
D:\repository\fund\output\backtest\trade_inception_present.md:49 | | 纳斯达克100 | NDX | 买卖 | 1006 | 0 | 50,300 | 日频（10Y日更，Forward PE按月对齐）；QDII 限购下建议小额跟投 |
D:\repository\fund\output\backtest\trade_inception_present.md:50 | | 标普500 | SPX | 买卖 | 824 | 0 | 41,200 | 日频（10Y日更，Forward PE按季对齐）；QDII 限购下建议小额跟投 |
D:\repository\fund\output\backtest\trade_inception_present.md:63 | | 纳斯达克100 | NDX | +189.8% | +9.3% | 0.71 | 0.70 | -35.6% | 中 |
D:\repository\fund\output\backtest\trade_inception_present.md:65 | | 标普500 | SPX | +125.9% | +7.1% | 0.60 | 0.56 | -33.9% | 中 |
D:\repository\fund\output\backtest\trade_inception_present.md:113 | ### 纳斯达克100 (NDX)
D:\repository\fund\output\backtest\trade_inception_present.md:123 | ### 标普500 (SPX)
[Notice: 14 items displayed; complete=true; TruncatedBy: none; nextOffset=14; omitted=0; total=14; failed=0.]
...
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom=D:\repository\fund; cwdSource=workingDirectory.]
[Notice: scanComplete=true; pageComplete=true; scannedFiles=4; skippedFiles=1; skipReasons={"pattern":1}; matchedObserved=3; matchedTotal=3.]
D:\repository\fund\output\backtest\trade_inception_present.html: bytes=13354536; modified=1796799594627
D:\repository\fund\output\backtest\trade_inception_present.md: bytes=72845; modified=1796799592972
D:\repository\fund\output\backtest\trade_inception_present_advice.json: bytes=6815; modified=1796797159991
[Notice: 3 items displayed; complete=true; TruncatedBy: none; nextOffset=3; omitted=0; failed=0.]
...
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
{'H30269': (1049, 52825.0), '000922': (1148, 57803.0), '930955': (660, 33305.0), '000688': (320, 39302.0), '399006': (673, 73332.0), 'NDX': (1006, 50300.0), 'SPX': (824, 41200.0)}

[exit code: 0]
...
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
.gitignore:33:output/	output/backtest/trade_inception_present.html
.gitignore:33:output/	output/backtest/trade_inception_present.md
.gitignore:33:output/	output/backtest/trade_inception_present_advice.json

[exit code: 0]
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
(no output)
[exit code: 0]
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
diff --git a/buy_amount_config.py b/buy_amount_config.py
index c353a00..16dbe93 100644
--- a/buy_amount_config.py
+++ b/buy_amount_config.py
@@ -44,6 +44,10 @@ def resolve_simulate_amount(
     if base_amt <= 0:
         return 0

+    # 美股（NDX/SPX）不参与涨跌缩放/年度预算：固定基准金额，与图表口径一致。
+    if str(code).strip().upper() in {"NDX", "SPX"}:
+        return base_amt
+
     reference_base = base_amt
     if is_annual_budget_enabled(amounts):
         by_ref = amounts.get("reference_by_code") if amounts else None

[exit code: 0]
**assistant [peer=github.com-tyvt-fund]**: 验收比对通过：HTML 内嵌 `ALL_DATA` 与 `.md` 交易统计 7 指数逐项一致，NDX=1006/50,300、SPX=824/41,200，其余 5 指数数值未变。生成产物在 gitignore 中，本次实际入库改动只有 `buy_amount_config.py`。现在精准提交该文件。

<!-- MEMORY_FIELDS
{
  "event_name": "backtest_output_validation",
  "goal": "Verify regenerated outputs",
  "summary": "On 2026-12-09, validation confirmed the HTML embedded ALL_DATA matched the Markdown trade statistics for all seven indices; NDX remained 1006 buys/0 sells and 50,300 invested, SPX remained 824 buys/0 sells and 41,200 invested, and the other five index values were unchanged. The generated outputs were gitignored, and only buy_amount_config.py was an actual repository change.",
  "ranges": "21-37,47-51,74,91-100,101",
  "source_extraction_id": "e17b22a8d9f845d8b306d5cf106a1842",
  "version": 1,
  "memory_type": "events"
}
-->