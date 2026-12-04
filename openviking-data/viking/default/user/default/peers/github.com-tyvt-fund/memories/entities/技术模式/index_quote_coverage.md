# 移除纯展示指数并补齐面板实时行情
交易回测面板需为全部指数提供实时行情，纯展示（chart-only）指数没有建议与实时数据，应移除该分支并让所有指数走统一数据管线。

## 问题根因
- 中证银行指数 399986 由 CHART_ONLY_INDICES（唯一项）标记为纯展示，不产生 advice 与实时行情。
- commit 6e99a96 已恢复 000300/000905/000852 三个宽基指数，但生成的 HTML advice 块仅 6 个指数，面板为过期产物，需要重跑刷新。
- 源码配置与生成物（HTML/advice）需同步，否则前端仍显示旧数据。

## 修复方案
- config/indices.py 删除 CHART_ONLY_INDICES（399986 为唯一项）；backtest_trade_signals.py 删除对应 import 与 collect_trade_chart_tables() 纯展示分支。
- 删除缓存 cache/cn/index_perf_399986.csv。
- 重跑 python backtest.py --mode trade（exit 0），自动刷新 advice，使下拉/ALL_DATA/DAILY_ADVICE_BY_CODE 均含 9 个指数、无 399986。
- 生成物（HTML/advice）均 gitignored 未提交，仅提交源码 2 处。

## 验证与归属
- 数据断言：9 个指数均有 tencentSymbol 与非空实时值（含新增 000300/000905/000852）；py_compile 通过，源码 grep 399986|CHART_ONLY_INDICES 无残留。
- agent-browser 实机逐项验证 PASS=9/FAIL=0，截图确认有效后已清理。
- 2026-12-04 提交 cb720fa 已推送 origin/master，远端 SHA 一致。
- 仓库 github.com-tyvt-fund；涉及文件 config/indices.py、backtest_trade_signals.py、cache/cn/index_perf_399986.csv。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "技术模式",
  "name": "index_quote_coverage",
  "source_extraction_id": "0b8213ed322c47d28fd6d48e4f1d37a7",
  "version": 1,
  "memory_type": "entities"
}
-->