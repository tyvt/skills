# Summary
On 2026-12-09, local commit f7a10fb ('fix:keep_NDX_SPG_backtest_amount_fixed') was created in D:\repository\fund with 4 insertions in buy_amount_config.py, adding an early return so NDX and SPX use fixed base amounts and skip change scaling and annual-budget handling.
# 2026-12-09 (Wednesday) ChatLog:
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
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
[master f7a10fb] fix:keep_NDX_SPG_backtest_amount_fixed
 1 file changed, 4 insertions(+)

[exit code: 0]

<!-- MEMORY_FIELDS
{
  "event_name": "amount_fix_commit",
  "goal": "Commit fixed US amounts",
  "summary": "On 2026-12-09, local commit f7a10fb ('fix:keep_NDX_SPG_backtest_amount_fixed') was created in D:\\repository\\fund with 4 insertions in buy_amount_config.py, adding an early return so NDX and SPX use fixed base amounts and skip change scaling and annual-budget handling.",
  "ranges": "96-102",
  "source_extraction_id": "e17b22a8d9f845d8b306d5cf106a1842",
  "version": 1,
  "memory_type": "events"
}
-->