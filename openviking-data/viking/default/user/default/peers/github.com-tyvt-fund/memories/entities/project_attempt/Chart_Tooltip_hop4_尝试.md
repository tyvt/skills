# Chart Tooltip hop4 尝试
这张卡片记录了基于日期的 Chart Tooltip 的被拒绝 hop4 实现，以及已验证的失败模式。

## 先前的尝试和代码
- hop1/hop2/hop3 的旧代码、计划和测试均已完成但被拒绝，已归档，不得重新运行。
- hop4 实现会话开始于 2026-12-08 07:04，位于 master 的 commit `799eba367a5c` 处，dirty=18，在 "plan approved + human confirmation" 边界期间于 166k>150k 触发，planning 之前零编辑且没有半成品状态。
- hop4 代码落到 master 工作目录中但未提交：`backtest_html.py` 添加了 `_advice_extract_ceil` (~L362)、`_advice_extract_derivation`、`_advice_fmt_price`、`_advice_recompute_condition` 和 `build_advice_by_date` (~L430)；`render_backtest_html` 添加了 `inline_by_code` 并注入了 `const ADVICE_BY_DATE`；`buildAdviceTipLines(code,date)` 使用了参数化查找；`setOption.tipLines` 变成了 `function(date)`；`web/chart_canvas.js` L293 hover 传入了 `this.tipLines(labels[idx2])`。
- `save_backtest_html` 没有收到 `daily_sections`，因此 hop4 从 HTML `__ADVICE_INLINE__` 的 `basis` 回填了 `ADVICE_BY_DATE`；旧计划 `D:/plan/fund/20261208-1455-chart-tooltip-historical-daily-metrics.md` 的 sha `de53b2459df94e386589b1680040b06994ba110105200436bd31f231c9148bc4` 已归档且无效。

## 验证和拒绝
- 验证运行了 `pytest tests/test_backtest_html.py -q`，21 项通过；运行了 `node --check web/chart_canvas.js` 和 `web/advice_engine.js` 两次；并重新生成了 `output/backtest/trade_inception_present.html`，大小为 2,727,961 bytes，`advice_json_len` 为 1,613,603；生成的 HTML 验证发现 `ADVICE_BY_DATE` 一次、`buildAdviceTipLines(code, date)` 一次、`tipLines: function (date)` 一次，`AE.getCurrentCard` 零次。
- 条件已回填（399006=4、000688=5、dividend/NDX=2），agent-browser 观察到 399006 的 changePct +1.73%→+0.93%、near-30-day low 1656→1592，以及 multiplier 0.83×→0.91×；dividend 没有 multiplier。
- 相关的 hop4 锚点是 `_table_to_series` L304-347、`build_chart_payload` L350-360、`render_backtest_html` L396、`buildAdviceTipLines` L982-999、`setOption.tipLines` L1026、`changeMultiplierFromPct` L1035、`BUY_AMOUNT_*` L1031-1034，以及 `save_backtest_html` L1232-1266。
- 截图 `C:/Users/Administrator/AppData/Local/Temp/chart-tooltip-daily-20261208-151324.png` 对应被拒绝的行为，已归档，在确认前不得删除。
- 用户拒绝 hop4，是因为非 recompute 条件（PEG、market PE percentile、drawdown add-on、spread percentile）仍使用今天的快照，因此历史买入日显示 "today not met"；旧的 "no recompute item echoes today's value" 规则被禁止。
- 观察到的状态是半完成的：change percentage、rolling low/high 和 multiplier 按日期正确变化，但 PEG、percentiles 和 drawdown 仍是今天的值；该功能保持未提交状态，frontend validation gate 失败，用户要求修改。
- 抽样检查的 `ADVICE_BY_DATE` 条目也有空的 `conditions` 数组，并疑似 `render path` 中缺少 `daily_sections`。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "project_attempt",
  "name": "chart_tooltip_hop4",
  "source_extraction_ids": [
    "2bad360c24cf4e58ab82b7dbffc46037",
    "90e429f55a9b48059dfbcf02caa6e214"
  ],
  "version": 1,
  "memory_type": "entities"
}
-->