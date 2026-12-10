
# 基金回撤加码
基金回撤加码规则定义了双创指数何时获得更大的买入倍数，以及红利指数如何被排除。

## 倍数规则
- `valuation_trend_sell.py:drawdown_amount_multiplier(pct_below_high, index_code=None)` 对红利指数返回 1.0 `H30269`, `000922`, and `930955`, 以及对缺失或无效的回撤返回 1.0。
- 它给 `399006` and `000688` 严格的阶梯 `>20%` -> 2x and `>30%` -> 3x; 其他指数或 `index_code=None` 保留旧版 `>=25%`/`>=35%` 阶梯以保持兼容。
- `tests/test_valuation_trend_sell.py` 记录了双创严格阶梯，并说明红利指数已移除加码，任何回撤深度下买入倍数恒为 1 倍。
- `backtest_break_even.py` 日线策略每期使用等权 `budget / n` ；回撤加码投资已被移除，总额归一化为 `budget`.
- `tests/test_addon_removed.py` and `tests/test_dividend_b_gate.py` 断言导出/回测中红利加码已移除，且红利 B 模式面板不含 `回撤加码` 项。

## 显示与配置
- `cn_broad_signal.py` and `cyb_signal.py` 在评分后为 `回撤加码` 追加一个仅用于显示的 `399006`/`000688` 条件，包含当前回撤、严格阶梯明细、 `show_if_buy=True`, and `mark_passed=_dd_mult > 1`; 它不影响 `need`, `base_buy`, or `为_buy`.
- `signal_format.py:215-218` 在收集 `show_if_buy` 为 true 而 `signal_eval.is_buy` 为 false 时跳过条件 `display_rows`.
- `config/__init__.py` 通配导入 `config.dividend`; `DIVIDEND_B_GATE_INDEX_CODES` is ("H30269", "000922", "930955").
- `config/buy_amount.py` 调用 `get_addon_ladder("399006")` 以获取双创阶梯。
- `export_advice_sqlite.py` 把双创阶梯发送到前端以一致地实时重算金额； `建议倍数` 仅适用于双创指数 `399006`/`000688`，不适用于红利或美股指数。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "financial_rule",
  "name": "fund_drawdown_addon",
  "source_extraction_id": "5041107f8a6541a483f48814d65cbed4",
  "version": 1,
  "memory_type": "entities"
}
-->