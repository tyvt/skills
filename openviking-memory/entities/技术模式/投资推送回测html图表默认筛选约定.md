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

## 2026-12-07 复查与待修
- 2026-12-07 代码复查发现 backtest_html.py 当前区间默认仍是「全量」：`DEFAULT_PERIOD = 'all'`、`all` option 带 `selected`、`default_filter_start = all_dates[0]`（全区间起点），与上述「默认当年」约定不一致；用户再次要求区间默认改为「当年」。
- 关键代码位置（2026-12-07 复查）：`default_filter_start = all_dates[0]` 在 `backtest_html.py:401`；`<option value="all" selected>` 在 :462、ytd 未选中在 :463；`const DEFAULT_PERIOD = 'all';` 在 :486；初始化 `applyPeriod(DEFAULT_PERIOD, ...)` 在 :1155，ytd 分支在 :534-535 用 `end.slice(0,4) + '-01-01'` 取当年 1/1、结束日取最后有数据的交易日；重置按钮在 :1149-1152；日期框 value 在 :471-472（JS 初始化会覆盖静态值）。改 `DEFAULT_PERIOD` 即可同时修正默认与重置。
- `tests/test_backtest_html.py:13-22` 已 import `render_backtest_html`，当前无 period/selected/default_start 相关断言，需补一条防回归。
- 本次复查仅做代码定位与计划，未改动生产代码；2026-12-07 计划 `session-c2798d11-a753-42a0-a3d7-fc1a867d310c`（title: 回测HTML面板默认区间改为当年）已获批：status=approved、human_confirmed=true、approved_version=1、approved_sha256=ba90b1a9db623f57e5cd6015bb45d4b2a181eb748084817c30dae14db00005e5，待实施。

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "投资推送回测HTML图表默认筛选约定",
  "source_extraction_id": "f8713bab6e394836837f5acf74b9ee47",
  "version": 5,
  "memory_type": "entities"
}
-->