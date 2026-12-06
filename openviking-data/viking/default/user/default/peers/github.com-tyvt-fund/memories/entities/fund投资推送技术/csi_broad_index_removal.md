# 移除沪深300、中证500、中证1000指数
2026-12-05 用户要求从投资推送项目移除沪深300(000300)、中证500(000905)、中证1000(000852)的数据、全部相关代码及面板项，已提交 d0b7163 并推送 origin/master。

## 需求与范围
- 用户要求移除三指数的配置、缓存数据、代码与面板项；经确认后扩大范围：一并移除 beta_300 个股因子、测试夹具与文档引用。
- 本工作反转此前恢复提交 6e99a96（该提交曾从 git 历史恢复 000300/000852 并新增 000905），使面板恢复为 6 个指数。
- 计划经审核 82/100，满足任务列表与改动前基线两道门禁；基线 pytest 的 4 处收集错误（缺 data.parquet_loader、nbformat）为改动前既有，与本次无关。

## 代码与数据清理
- config/indices.py 移除三指数常量与 CN_BROAD_INDICES 成员；config/cn_broad.py 删除三组阈值；买入金额、卖出开关、行情符号、参数扫描、文档覆盖表同步清理。
- 未跟踪的 docs/backtest_validation.md 删除三指数分析行（该文件仍未纳入提交）；beta_300 因子、测试夹具与文档引用一并清理。
- 本地数据删除 6 个缓存 CSV、position_allocation.json，清理 DuckDB 中三指数 118,344 条行情点及指标/序列行（操作前备份，验证后删除备份）。
- 提交 d0b7163（16 文件，+15/−188）已推送至 origin/master。

## 面板重生成与验证
- 重生成回测面板与建议 sidecar；发现 HTML 内嵌 sidecar 过期建议数据，先重生成 sidecar 再做浏览器验证。
- 面板仅剩 6 个指数（NDX、SPX、H30269、000922、399006、000688）；agent-browser 实机验证下拉无三指数残留，截图证据经用户确认。
- compileall 通过、test_backtest_html.py 13 项通过、backtest_trade_signals.py/push.py/dry-run 均退出 0；临时截图、日志与备份已清理。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "fund投资推送技术",
  "name": "csi_broad_index_removal",
  "source_extraction_id": "2e495099860246e1b5a89998d19ac0d0",
  "version": 1,
  "memory_type": "entities"
}
-->