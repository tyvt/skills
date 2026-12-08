# Summary
On 2026-12-08, the drawdown add-on (回撤加码) multiplier was removed from the dividend B strategy; it now uses a constant 1× multiple and a unified 10% price-drawdown gate across dividend indices H30269, 000922, and 930955, with investment stopping below 10% drawdown or when price data is missing. Seven add-on test cases were deleted from test_dividend_b_gate.py and test_valuation_trend_sell.py, and 47 remaining targeted tests passed.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=github.com-tyvt-fund]**: The file D:\repository\fund\backtest_break_even.py has been updated successfully.
**user [peer=github.com-tyvt-fund]**: The file D:\repository\fund\backtest_break_even.py has been updated successfully.
**assistant [peer=github.com-tyvt-fund]**: 生产代码 8 步完成。现在改测试（步骤 5）——先看 test_valuation_trend_sell.py 红利单测改为恒 1×，再看 test_dividend_b_gate.py 需删哪些断言：
**user [peer=github.com-tyvt-fund]**: The file D:\repository\fund\tests\test_valuation_trend_sell.py has been updated successfully.
**assistant [peer=github.com-tyvt-fund]**: 读取 test_dividend_b_gate.py 尾部，确认待删的加码显示口径测试完整边界：
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom=D:\repository\fund; cwdSource=workingDirectory.]
=== FILE: D:\repository\fund\tests\test_dividend_b_gate.py (Lines 192-244 of 244) ===
[Notice: revision=4efebfec5f5a9a70557746e1e56adf8b2b51bb090d75d1595e9453c966ae85ad; bytes=10082.]
192 | def test_addon_display_fields_do_not_change_score_or_signal():
193 |     """展示字段不参与评分：is_buy/score/total 与仅含基础字段时等价。"""
194 |     result = _eval("H30269", 45.0, 30.0, pct_below_high=0.25)
195 |     base_criteria = [
196 |         {k: v for k, v in c.items() if k not in ("show_if_buy", "mark_passed")}
197 |         for c in result["criteria"]
198 |     ]
199 |     applicable = [c for c in base_criteria if c.get("applicable", True)]
200 |     assert sum(1 for c in applicable if c["passed"]) == 4
201 |     assert len(applicable) == 4
202 |     assert result["is_buy"] is True
203 |     assert result["signal_short"] == SIGNAL_BUY
204 |
205 |
206 | # --- 价格位置闸门（三指数统一回撤≥10%）---
207 |
208 |
209 | @pytest.mark.parametrize("code", DIVIDEND_CODES)
210 | def test_price_gate_stop_below_floor(code):
211 |     """回撤不足 10% 停投（三指数统一，不差异化）。"""
212 |     assert is_buy_signal(0.03, 45.0, 30.0, code, pct_below_high=0.099) is False
213 |     assert is_buy_signal(0.03, 45.0, 30.0, code, pct_below_high=0.0) is False
214 |
215 |
216 | @pytest.mark.parametrize("code", DIVIDEND_CODES)
217 | def test_price_gate_buy_at_and_above_floor(code):
218 |     """回撤恰好 10% 及更深放行。"""
219 |     assert is_buy_signal(0.03, 45.0, 30.0, code, pct_below_high=0.10) is True
220 |     assert is_buy_signal(0.03, 45.0, 30.0, code, pct_below_high=0.20) is True
221 |
222 |
223 | def test_price_gate_missing_field_stops():
224 |     """未提供 pct_below_high（None）视为停投，避免无价格数据时误买。"""
225 |     for code in DIVIDEND_CODES:
226 |         assert is_buy_signal(0.03, 45.0, 30.0, code) is False
227 |
228 |
229 | def test_price_gate_config_single_source():
230 |     """describe 暴露统一 floor，三指数同值 0.10。"""
231 |     from config import DIVIDEND_B_BUY_MIN_PCT_BELOW_HIGH
232 |
233 |     assert DIVIDEND_B_BUY_MIN_PCT_BELOW_HIGH == 0.10
234 |     for code in DIVIDEND_CODES:
235 |         assert describe_dividend_b_gate(code)["pct_below_high_floor"] == 0.10
236 |
237 |
238 | def test_price_gate_panel_criterion_and_failed_summary():
239 |     """面板价格回撤条目与 is_buy 一致，停投时进入未达标项。"""
240 |     result = _eval("H30269", 45.0, 30.0, pct_below_high=0.05)
241 |     assert result["is_buy"] is False
242 |     price_item = next(c for c in result["criteria"] if c["name"] == "价格回撤")
243 |     assert price_item["passed"] is False
244 |     assert "价格回撤" in result["summary"]
[Notice: 53 items displayed; complete=true; TruncatedBy: none; nextOffset=245; omitted=0; matched=244; failed=0.]
**assistant [peer=github.com-tyvt-fund]**: 改 test_dividend_b_gate.py：准则名断言去掉「回撤加码」、删 ladder_text 测试、删加码行显示口径整段：
**user [peer=github.com-tyvt-fund]**: The file D:\repository\fund\tests\test_dividend_b_gate.py has been updated successfully.
**assistant [peer=github.com-tyvt-fund]**: 删加码行显示口径整段（原 :151-203）。用连续块删除，保留后面的价格闸门测试段：
**user [peer=github.com-tyvt-fund]**: The file D:\repository\fund\tests\test_dividend_b_gate.py has been updated successfully.
**assistant [peer=github.com-tyvt-fund]**: 删段后可能有未使用 import，先跑单测 + 检查残留引用（并行）：
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
...............................................                          [100%]
47 passed in 0.37s

[exit code: 0]

<!-- MEMORY_FIELDS
{
  "event_name": "dividend_addon_removed",
  "goal": "Remove dividend add-on logic",
  "summary": "On 2026-12-08, the drawdown add-on (回撤加码) multiplier was removed from the dividend B strategy; it now uses a constant 1× multiple and a unified 10% price-drawdown gate across dividend indices H30269, 000922, and 930955, with investment stopping below 10% drawdown or when price data is missing. Seven add-on test cases were deleted from test_dividend_b_gate.py and test_valuation_trend_sell.py, and 47 remaining targeted tests passed.",
  "ranges": "0-32",
  "source_extraction_id": "34cd4131cbfb4de082ca5a555edec9ae",
  "version": 1,
  "memory_type": "events"
}
-->