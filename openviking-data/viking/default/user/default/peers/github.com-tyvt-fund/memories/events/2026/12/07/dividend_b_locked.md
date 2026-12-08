# Summary
On 2026-12-06, the dividend B rule was locked: a short percentile gate with spread floor 20 and PE ceiling 90 for H30269, 000922, and 930955, plus strict-threshold drawdown add-on ladders of >0.20→3.0 and >0.10→2.0 for H30269/000922 and >0.08→2.0 for 930955.
# 2026-12-07 (Monday) ChatLog:
**user [peer=github.com-tyvt-fund]**: ...178 | SPREAD_PERCENTILE_MIN_DAYS = DIVIDEND_SPREAD_PERCENTILE_MIN_DAYS
179 |
180 |
181 | # --- B 规则：短分位闸门 + 按指数差异化回撤加码（2026-12-06 锁定）---
182 | # 闸门阈值用面板 0-100 分位尺度；回撤阶梯用 pct_below_high 的 0-1 小数尺度。
183 | DIVIDEND_B_STOP_SPREAD_PCT_FLOOR = _env_float_any(
184 |     ("DIVIDEND_B_STOP_SPREAD_PCT_FLOOR",), 20.0
185 | )
186 | DIVIDEND_B_STOP_PE_PCT_CEIL = _env_float_any(
187 |     ("DIVIDEND_B_STOP_PE_PCT_CEIL",), 90.0
188 | )
189 | DIVIDEND_B_GATE_INDEX_CODES = ("H30269", "000922", "930955")
190 |
191 | # 严格 > 阈值才加码，与回测 ladder_mult 口径一致。
192 | DIVIDEND_ADDON_LADDER = {
193 |     "H30269": ((0.20, 3.0), (0.10, 2.0)),
194 |     "000922": ((0.20, 3.0), (0.10, 2.0)),
195 |     "930955": ((0.08, 2.0),),
196 | }
197 |
198 | # 双创（创业板 399006 / 科创50 000688）回撤加码阶梯（2026-12-07 用户确认）。...

<!-- MEMORY_FIELDS
{
  "event_name": "dividend_b_locked",
  "goal": "Lock dividend B gate rules",
  "summary": "On 2026-12-06, the dividend B rule was locked: a short percentile gate with spread floor 20 and PE ceiling 90 for H30269, 000922, and 930955, plus strict-threshold drawdown add-on ladders of >0.20→3.0 and >0.10→2.0 for H30269/000922 and >0.08→2.0 for 930955.",
  "ranges": "44-49",
  "source_extraction_id": "0c83353f306745b6a319c5a133c84123",
  "version": 1,
  "memory_type": "events"
}
-->