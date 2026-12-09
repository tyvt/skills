# spread_10y_percentile停投口径
`spread_10y_percentile`（近 10 年利差分位）在 2026-12-06 已核对为策略 C 的 10 年利差分位停投字段；旧记录「仅报告展示」不再作为当前结论。

## 当前用途
- `assess_spread_10y_level()` 将 `spread_10y_percentile >= 75%` 判为「利差偏高」并作为停投信号，对应策略 C 的「近10年利差分位 >75% 停投」一票否决口径。
- `core.py:81` 把 NaN 10 年分位按 OK/可买处理；回测中 930955 面板起点 2017-05-05，三只指数近3年 10 年分位均有值（726/727 天）。
- 策略 C 回测跑输 B 且多数窗口跑输 A，停投方向被判定反了；2026-12-06 已明确放弃 C、锁定 B（短分位<20%/PE>90 停投），本字段不再是当前采用的停投口径；生产代码未因该结论改动（生产改动计划待人工确认）。

## 易混点
- 勿与 `spread_percentile`（滚动分位，参与现有买卖）混用；两者口径不同。
- 10 年分位 >75% 表示利差处于近10年高位、红利便宜；把它当停投会挡住低估值筹码。

## 验证与归属
- 2026-12-06 会话核对：`spread_10y_percentile` 存在面板；`assess_spread_10y_level()` 与 `core.py:81` 的口径按上述处理。
- 旧证据：会话 e5c67d81 行字段表曾标注 `spread_10y_percentile` 为「仅报告展示（core.py），不买不卖」；涉及文件 core.py、config.py、dividend_data.py、cn_broad_signal.py；所属项目：投资推送；来源会话ID：e5c67d81-0582-416c-beaf-bfc275c07e8e。

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "spread_10y_percentile停投口径",
  "source_extraction_id": "1c78ffc7f9ac4350b148b0e69e395b3a",
  "version": 3,
  "memory_type": "entities"
}
-->