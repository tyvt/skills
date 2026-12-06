# 投资推送回测HTML图表默认筛选约定
backtest_html.py 生成的交互图表须使用固定的按日横轴与日期区间，重置操作须恢复该默认而非全回测区间。

## 默认图表设置
- 横轴固定为日；年/月/日下拉已于 2026-12-05 移除，买点均按日。
- 默认日期范围为当年 1 月 1 日至今天；若行情未更新到今天，结束日取最后有数据的交易日。
- 「重置」须恢复上述默认，而不是回到整个回测区间的起止日。

## 生效方式
- 修改 backtest_html.py 后须重新跑回测生成 HTML 才生效；原 run_backtest_inception.bat 截至 2026-11-30 已不存在。
- 2026-12-05 确认重跑入口为 python backtest.py -m trade，会执行全量回测并生成自包含 HTML；无 npm build。

## 验证与归属
- 早期验证证据：会话 194c1fa9 最终结论为横轴默认日、日期默认当年 1/1 到当天、重置不再回到全区间。
- 2026-12-05 浏览器实机确认：工具栏无横轴下拉，图例改为「横轴为日」。
- 涉及文件：backtest_html.py；原 run_backtest_inception.bat 已不存在（2026-11-30）。
- 所属项目：投资推送；来源会话ID：194c1fa9-e4a4-4b24-a1b6-32a7114a60a6


<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "投资推送回测HTML图表默认筛选约定",
  "source_extraction_id": "c58f2cd62fd5446b9f3ced7f62002dec",
  "version": 3,
  "memory_type": "entities"
}
-->