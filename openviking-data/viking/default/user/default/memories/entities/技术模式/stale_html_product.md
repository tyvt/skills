# 生成HTML产物未重生成导致改动不生效
当代码改动位于 Python 生成模板中时，已存在的 HTML 产物不会自动更新，必须重新生成产物才能生效，否则用户打开后仍看到旧行为。

## 问题根因
- 改动在 Python 生成模板（backtest_html.py）中，但实际产物是预先生成的静态 HTML
- 相关任务 hop1 只改了模板并生成一个 TEMP 验证页，实际产物 output/backtest/trade_inception_present.html 从未重新生成
- 产物修改时间 11:13:22 早于改码时间 13:52，确认产物先于改动生成
- 产物 :624 仍为 setInterval(liveRefresh, 60000)、:562 仍为原始 fields[30]，是用户反馈"并没有5s刷新"的真正根因

## 排查与修复
- 直接检查产物文件关键代码行（setInterval 间隔）确认是否为旧代码，而非只看模板源码
- 比对产物修改时间与代码改动时间，确认产物是否先于改动生成
- 模板新代码已就位：:994 为 setInterval(liveRefresh, 5000)、:158 文案已改
- 修复后必须重新生成实际产物，并 grep 核对关键行由 60000 变为 5000

## 验证与归属
- 所属项目：fund-realtime-5s-trading（回测面板实时行情 5s 刷新，仅交易时段）
- 关联新需求：时间戳格式化为 YYYY-MM-DD HH:MM:SS（backtest_html.py:906/:966），需走 plan_review 与人工确认
- 来源会话时间：2026-12-04

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "stale_html_product",
  "source_extraction_id": "0634a163fb834a7d9d1dacb11bc6e02d",
  "version": 1,
  "memory_type": "entities"
}
-->