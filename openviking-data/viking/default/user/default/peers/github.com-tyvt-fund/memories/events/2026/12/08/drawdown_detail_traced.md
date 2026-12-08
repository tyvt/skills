# Summary
On 2026-12-08, exploration found that the drawdown add-on criteria for index codes 399006 and 000688 in cyb_signal.py and cn_broad_signal.py call drawdown_amount_multiplier with pct_below_high but display only the ladder and current multiplier.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=github.com-tyvt-fund]**: ✓
PEG(近5年增速)
1.56（需≤2.2，增速 16.6%）
✓
近30日低点
近90日低 2,183.58（买入需≤2,401.94）
✓
大盘PE分位
47.6（需≤60）
✓
回撤加码
>20%→2倍、>30%→3倍（严格大于）；当前 3倍
近30日和近90日冲突了，到底是什么，回撤加码，当前盘中点位回撤百分之是多少没展示
...
**assistant [peer=github.com-tyvt-fund]**: Let me find where these condition names and the drawdown detail are defined across the repo.
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom=D:\repository\fund; cwdSource=workingDirectory.]
[Notice: scanComplete=true; pageComplete=true; scannedFiles=195; skippedFiles=152; skipReasons={"excluded":3,"pattern":151}; matchedObserved=15; matchedTotal=15.]
D:\repository\fund\backtest_html.py:998 |     function changeMultiplierFromPct(pct) {{
D:\repository\fund\backtest_html.py:1124 |             const mult = changeMultiplierFromPct(parsed.pct);
D:\repository\fund\cn_broad_signal.py:277 |     # 回撤加码仅展示，不参与评分/买入判定；双创阶梯 >20%→2倍、>30%→3倍。
D:\repository\fund\cn_broad_signal.py:287 |                 "回撤加码",
D:\repository\fund\cn_broad_signal.py:289 |                 f">20%→2倍、>30%→3倍（严格大于）；当前 {_dd_mult:g}倍",
D:\repository\fund\core.py:115 |                 "回撤加码",
D:\repository\fund\core.py:117 |                 f"{gate['ladder_text']}；当前 {dd_mult:g}倍",
D:\repository\fund\cyb_signal.py:218 |     # 回撤加码仅展示，不参与评分/买入判定；双创阶梯 >20%→2倍、>30%→3倍
D:\repository\fund\cyb_signal.py:227 |                 "回撤加码",
D:\repository\fund\cyb_signal.py:229 |                 f">20%→2倍、>30%→3倍（严格大于）；当前 {_dd_mult:g}倍",
D:\repository\fund\daily_sync_and_regen.py:4 | 判定口径：仅当同步后 max(ts_point.trade_date) 严格大于同步前，才判定为
D:\repository\fund\export_advice_sqlite.py:5 | - 静态条件（利差分位/PE分位/大盘PE分位/PEG/回撤加码）由 Python 同步脚本在
D:\repository\fund\export_advice_sqlite.py:87 |     # 双创回撤加码阶梯下发前端，供实时金额重算按同一口径乘倍数
D:\repository\fund\sell_trailing.py:409 |     """PE 分位清仓判定：市场与自身分位为「或」关系，严格大于阈值即触发。
D:\repository\fund\valuation_trend_sell.py:25 |     """252 日高点回撤加码倍数。
[Notice: 15 items displayed; complete=true; TruncatedBy: none; nextOffset=15; omitted=0; total=15; failed=0.]
**assistant [peer=github.com-tyvt-fund]**: Let me read the key generation points to understand both discrepancies.
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom=D:\repository\fund; cwdSource=workingDirectory.]
=== FILE: D:\repository\fund\cyb_signal.py (Lines 205-244 of 342) ===
[Notice: revision=2e481fc824c18bfcb4be0ced6c68d912f0caf8cf555e803d376a03731463cec0; bytes=11687.]
205 |         buy_criteria.append(price_criterion)
206 |     buy_criteria.append(
207 |         make_criterion(
208 |             "大盘PE分位",
209 |             market_ok,
210 |             market_detail,
211 |             "全市场估值偏贵，非系统性底部",
212 |             applicable=market_applicable,
213 |         )
214 |     )
215 |
216 |     criteria = [c for c in buy_criteria if c["applicable"]]
217 |     score = sum(1 for c in criteria if c["passed"])
218 |     # 回撤加码仅展示，不参与评分/买入判定；双创阶梯 >20%→2倍、>30%→3倍
219 |     if snapshot.get("code") in ("399006", "000688"):
220 |         from valuation_trend_sell import drawdown_amount_multiplier
221 |
222 |         _dd_mult = drawdown_amount_multiplier(
223 |             snapshot.get("pct_below_high"), snapshot.get("code")
224 |         )
225 |         criteria.append(
226 |             make_criterion(
227 |                 "回撤加码",
228 |                 True,
229 |                 f">20%→2倍、>30%→3倍（严格大于）；当前 {_dd_mult:g}倍",
230 |                 show_if_buy=True,
231 |                 mark_passed=_dd_mult > 1,
232 |             )
233 |         )
234 |     is_buy = (
235 |         peg_hist_ok
236 |         and price_position_ok(snapshot.get("pct_above_low"), max_above_low)
237 |         and market_ok
238 |     )
239 |
240 |     if is_buy and not rebuy_allowed_after_take_profit(
241 |         close=snapshot.get("close"),
242 |         cost_basis=snapshot.get("recent_signal_buy_avg"),
243 |         peak_price=snapshot.get("peak_since_last_buy"),
244 |         max_gain_pct=SELL_REBUY_MAX_GAIN_PCT,
[Notice: 40 items displayed; complete=false; TruncatedBy: worker-limit; nextOffset=245; omitted=98; matched=342; failed=0.]
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom=D:\repository\fund; cwdSource=workingDirectory.]
=== FILE: D:\repository\fund\cn_broad_signal.py (Lines 265-299 of 536) ===
[Notice: revision=8bb7255cb2c407121263bb8bcffbc83a5f0b6a404a5abe1fb2197a0fc162f17c; bytes=19665.]
265 |         make_criterion(
266 |             "大盘PE分位",
267 |             market_ok,
268 |             market_detail,
269 |             "全市场估值偏贵，非系统性底部",
270 |             applicable=market_applicable,
271 |         )
272 |     )
273 |
274 |     applicable = [c for c in criteria if c["applicable"]]
275 |     score = sum(1 for c in applicable if c["passed"])
276 |     total = len(applicable)
277 |     # 回撤加码仅展示，不参与评分/买入判定；双创阶梯 >20%→2倍、>30%→3倍。
278 |     # 插在 total 计算之后，避免改变 need/base_buy/is_buy。
279 |     if snapshot.get("code") in ("399006", "000688"):
280 |         from valuation_trend_sell import drawdown_amount_multiplier
281 |
282 |         _dd_mult = drawdown_amount_multiplier(
283 |             snapshot.get("pct_below_high"), snapshot.get("code")
284 |         )
285 |         applicable.append(
286 |             make_criterion(
287 |                 "回撤加码",
288 |                 True,
289 |                 f">20%→2倍、>30%→3倍（严格大于）；当前 {_dd_mult:g}倍",
290 |                 show_if_buy=True,
291 |                 mark_passed=_dd_mult > 1,
292 |             )
293 |         )
294 |     if total >= 3:
295 |         need = max(cfg["buy_min_pass_score_floor"], total - 1)
296 |     else:
297 |         need = max(1, total)
298 |     base_buy = (
299 |         (spread_ok or not cfg["buy_require_spread"])
[Notice: 35 items displayed; complete=false; TruncatedBy: worker-limit; nextOffset=300; omitted=237; matched=536; failed=0.]
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom=D:\repository\fund; cwdSource=workingDirectory.]
=== FILE: D:\repository\fund\core.py (Lines 95-129 of 423) ===
[Notice: revision=581e1a66ea93c2b8a78e9d2be5679603d64fcc801b961be89b8fd9611c83bc20; bytes=15113.]
95 |                 (
96 |                     f"{pct_text(pe_pct)}（需≤{gate['pe_ceil']:.0f}%）"
97 |                     if pe_valid
98 |                     else "—（NaN 不触发）"
99 |                 ),
100 |                 "PE 分位高于闸门上限",
101 |                 applicable=pe_valid,
102 |             ),
103 |             make_criterion(
104 |                 "价格回撤",
105 |                 price_ok_b,
106 |                 (
107 |                     f"{float(price_below):.1%}（需≥{gate['pct_below_high_floor']:.0%}）"
108 |                     if price_valid
109 |                     else "—（NaN 停投）"
110 |                 ),
111 |                 "距252日高点回撤不足",
112 |                 applicable=price_valid,
113 |             ),
114 |             make_criterion(
115 |                 "回撤加码",
116 |                 True,
117 |                 f"{gate['ladder_text']}；当前 {dd_mult:g}倍",
118 |                 applicable=True,
119 |                 show_if_buy=True,
120 |                 mark_passed=dd_mult > 1,
121 |             ),
122 |         ]
123 |         is_buy_b = buy_eval.get("is_buy", False)
124 |         failed_b = [
125 |             c["name"] for c in b_criteria if c["applicable"] and not c["passed"]
126 |         ]...

<!-- MEMORY_FIELDS
{
  "event_name": "drawdown_detail_traced",
  "goal": "Locate drawdown omission",
  "summary": "On 2026-12-08, exploration found that the drawdown add-on criteria for index codes 399006 and 000688 in cyb_signal.py and cn_broad_signal.py call drawdown_amount_multiplier with pct_below_high but display only the ladder and current multiplier.",
  "ranges": "0,91-147",
  "source_extraction_id": "8630398bb495433f854b52da00cc86df",
  "version": 1,
  "memory_type": "events"
}
-->