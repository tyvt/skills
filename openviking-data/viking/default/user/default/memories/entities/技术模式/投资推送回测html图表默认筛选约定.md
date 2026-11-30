---
audit_status: valid
last_checked: 2026-11-29T13:23:31+08:00
verdict_note: fund/backtest_html.py 实机 DEFAULT_GRANULARITY='day'、ytd 起点 end.slice(0,4)+'-01-01'、resetBtn 恢复默认，与记忆一致。
---
# 投资推送回测HTML图表默认筛选约定
backtest_html.py 生成的交互图表须使用固定的默认横轴粒度与日期区间，重置操作须恢复该默认而非全回测区间。

## 默认图表设置
- 默认横轴粒度设为「日」（非「月」）
- 默认日期范围为当年 1 月 1 日至今天；若行情未更新到今天，结束日取最后有数据的交易日
- 「重置」须恢复上述默认，而不是回到整个回测区间的起止日

## 生效方式
- 修改 backtest_html.py 后须重新跑回测生成 HTML 才生效；原 run_backtest_inception.bat 截至 2026-11-30 已不存在，重跑入口点已变化（新入口待确认）
- 验证证据：会话 194c1fa9 最终结论（横轴默认日、日期默认当年1/1到当天、重置不再回到全区间）
- 涉及文件：backtest_html.py；原 run_backtest_inception.bat 已不存在（2026-11-30）
- 所属项目：投资推送；来源会话ID：194c1fa9-e4a4-4b24-a1b6-32a7114a60a6

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "投资推送回测HTML图表默认筛选约定",
  "source_extraction_id": "836d38ea66c3427f8fd7106acca102e2",
  "version": 2,
  "memory_type": "entities"
}
-->