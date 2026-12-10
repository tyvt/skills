# Daily Advice Panel（记录）


# Daily Advice Panel
每日建议面板是 `D:\repository\fund` 回测工作流中一个自动生成的 HTML 区块，用于展示当前买入/卖出建议。
## 建议载荷
- `build_advice_by_code()` 构建一个按代码索引的字典，包含 code、name、title、signal、signalClass、changePct、mult、amount、reason、priceDisplay、conditions 和 tencentSymbol。
- `_advice_change_and_amount()` 解析实时涨跌幅，并用 `change_multiplier()` 按 `round(BUY_AMOUNT_DEFAULT * mult)` 计算金额。
- `render_daily_advice_block()` 嵌入 `window.__ADVICE_INLINE__`、一个 `advice-card-host`、一条实时价格行以及起止标记。
## 刷新路径
- `push.py` 通过 `refresh_panel()` 刷新面板，后者对 `PANEL_PATH` 调用 `backtest_html.refresh_daily_advice()`。
- `refresh_daily_advice()` 只重写 `DAILY_ADVICE_START`/`DAILY_ADVICE_END` 区块，并通过原子写入保留图表数据。
- `PANEL_PATH` 为 `BACKTEST_OUTPUT_DIR / f"{BACKTEST_TRADE_PRESENT_LABEL}.html"`。
## 解析
- `_parse_conditions(text)` 解析形如 `✓/✗ name: detail` 的分节行，并在标记为 `✓` 时设置 `passed`。
- 它按 `:` 或 `：` 拆分名称与详情，为 `趋势熔断` 条件添加提示，并由 `build_advice_by_code()` 调用。
- 解析器测试位于 `tests\test_backtest_html.py`。
## 验证
- `refresh_panel()` 检查起止标记、建议卡片或 `advice-card-host`，以及不存在 `生成失败` 生成失败标记。
- 当面板缺少有效建议卡片或报告生成失败时，抛出 `RuntimeError`。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "software_feature",
  "name": "daily_advice_panel",
  "source_extraction_id": "6a4197d890d7412db9e4510699d4a254",
  "version": 1,
  "memory_type": "entities"
}
-->