# HTML 统计行
HTML 统计行是生成的回测页面中的客户端指标摘要，根据嵌入数据汇总模拟交易。

## 已确认定义
- 2026-12-09，用户确认 absolute return NAV 为期末市值 ÷ 累计投入资金，对应用户的“NAV 1.82”依据。
- 2026-12-09，用户确认 capital utilization 为平均持仓市值 ÷ 累计投入资金；这解决了此前关于无预算上限模型没有分母的歧义。
- 2026-12-09，用户确认 holding-period maximum loss 为持有期内 maximum(cost − market value)，单位为元。

## 计算
- 该统计行由 JS 在 `simulateTradeStats()` 和 `buildStatsText()`（`backtest_html.py:1025`）中在客户端构建；没有 Python 对应实现会产生这些精确数字。
- 因此，要与回测匹配，需要验证嵌入的交易数据等于回测输出，并且 JS 统计逻辑与 Python 指标定义一致。
- `vAmt` 是实际买入金额，包括约 50 元基数 × 变动系数 × 双创乘数（2×/3×），因此金额指标可以复用 `vAmt`。
- `simulateTradeStats(filtered)` 根据筛选后的收盘日计算 `sampleDays`，根据买入计算 `buyCount`，并跟踪 `totalBought`、`costBasis`、`maxFloatLoss`、`cash`、`units`、`navs`、`holdings`、`flows` 和 `flowDates`。
- 每次符合条件的买入都会增加 `amt / c` 个 units、`totalBought`、`costBasis` 和现金流 `amt`；每次在 units 为正时卖出都会将所有 units 转换为 cash，并将 `costBasis` 重置为 0；终值为 `cash + units * lastClose`，`returnPct=(terminal-totalBought)/totalBought*100`，`navMultiple=terminal/totalBought`，`capitalUtilPct=average holdings/totalBought*100`，且 `maxFloatLoss` 根据跟踪的浮亏赋值。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "metric_concept",
  "name": "html_stats_row",
  "source_extraction_id": "b718d6547ba340e4a87f1e0a5d425824",
  "version": 1,
  "memory_type": "entities"
}
-->