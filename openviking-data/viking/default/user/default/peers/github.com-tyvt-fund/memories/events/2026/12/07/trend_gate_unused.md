# Summary
On 2026-12-07, code review confirmed that cyb_signal's is_buy never uses ma_slope_pct or below_ma, so the B-group no_trend and no_drawdown ablations could not change buy decisions.
# 2026-12-07 (Monday) ChatLog:
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom=D:\repository\fund; cwdSource=workingDirectory.]
[Notice: scanComplete=true; pageComplete=true; scannedFiles=1; skippedFiles=0; skipReasons={}; matchedObserved=2; matchedTotal=2.]
D:\repository\fund\cyb_signal.py:125 |     year_range = snapshot.get("year_range_position")
D:\repository\fund\cyb_signal.py:260 |     year_range = snapshot.get("year_range_position")
[Notice: 2 items displayed; complete=true; TruncatedBy: none; nextOffset=2; omitted=0; total=2; failed=0.]
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom=D:\repository\fund; cwdSource=workingDirectory.]
=== FILE: D:\repository\fund\cyb_signal.py (Lines 224-255 of 322) ===
[Notice: revision=17fdbca1d1e8ee97370b24a14425e89dc15a2e442ac9d3dff435585f6cfbee10; bytes=10993.]
224 |         max_gain_pct=SELL_REBUY_MAX_GAIN_PCT,
225 |         first_stage_gain_pct=(
226 |             float(CYB_SELL_STAGES[0]["gain_pct"]) if CYB_SELL_STAGES else 0.50
227 |         ),
228 |         gate_enabled=SELL_REBUY_GATE_ENABLED,
229 |     ):
230 |         is_buy = False
231 |
232 |     is_sell, sell_reasons = cyb_valuation_sell_decision(
233 |         {**snapshot, "peg_historical": peg_historical}
234 |     )
235 |
236 |     if is_buy:
237 |         signal_short = SIGNAL_BUY
238 |         summary = "PEG(5年) 可接受，且价格/趋势达标"
239 |     elif is_sell:
240 |         signal_short = SIGNAL_SELL
241 |         summary = "触发波段卖出: " + "；".join(sell_reasons)
242 |     else:
243 |         signal_short = SIGNAL_HOLD
244 |         failed = [c["name"] for c in criteria if not c["passed"]]
245 |         summary = f"未达标项: {'、'.join(failed)}" if failed else "指标接近但未同时满足买入条件"
246 |
247 |     return {
248 |         "peg_historical": peg_historical,
249 |         "historical_growth": hist_growth,
250 |         "is_buy": is_buy,
251 |         "is_sell": is_sell,
252 |         "score": score,
253 |         "signal_short": signal_short,
254 |         "criteria": criteria,
255 |         "summary": summary,
[Notice: 32 items displayed; complete=false; TruncatedBy: worker-limit; nextOffset=256; omitted=67; matched=322; failed=0.]
**assistant [peer=github.com-tyvt-fund]**: 已确认：`cyb_signal` 的 `is_buy` 从未使用 `ma_slope_pct`/`below_ma`，所以 B 组某些消融项无法改变买入。现在直接诊断零效应的消融组。

<!-- MEMORY_FIELDS
{
  "event_name": "trend_gate_unused",
  "goal": "Confirm trend gate unused",
  "summary": "On 2026-12-07, code review confirmed that cyb_signal's is_buy never uses ma_slope_pct or below_ma, so the B-group no_trend and no_drawdown ablations could not change buy decisions.",
  "ranges": "72-89",
  "source_extraction_id": "968cb1fcf3504d3aa34abd669bbd3bae",
  "version": 1,
  "memory_type": "events"
}
-->