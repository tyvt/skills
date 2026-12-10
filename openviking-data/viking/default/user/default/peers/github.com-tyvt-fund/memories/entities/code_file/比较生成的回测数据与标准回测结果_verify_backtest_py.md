# 文档：_verify_html_vs_backtest.py
_verify_html_vs_backtest.py 是基金仓库中的验证脚本，用于比较生成的 HTML 回测数据与标准回测结果。

## 用途
- 路径：`D:\repository\fund\_verify_html_vs_backtest.py`。
- 计划从生成的 HTML 中提取嵌入的 `ALL_DATA`，按指数聚合，并将买入次数、卖出次数和总投资额与回测报告进行比较。
- 它用于检查渲染后的 HTML 数据是否与回测输出一致，而不是重新计算策略。

## 范围
- 比较目标是客户端统计一致性和 JS/Python 指标定义对齐。
- 它关注交易统计字段，而不是 UI 样式或图表渲染。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "code_file",
  "name": "verify_backtest_py",
  "source_extraction_id": "b718d6547ba340e4a87f1e0a5d425824",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "code_file",
  "name": "verify_backtest_py",
  "source_extraction_id": "b718d6547ba340e4a87f1e0a5d425824",
  "version": 1,
  "memory_type": "entities"
}
-->