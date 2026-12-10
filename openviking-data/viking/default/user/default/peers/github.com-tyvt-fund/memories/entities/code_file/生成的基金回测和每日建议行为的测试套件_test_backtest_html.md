# test backtest html.py（实体记录）
`tests/test_backtest_html.py` 是用于生成的基金回测 HTML 和每日建议行为的 pytest 测试套件。

## 覆盖范围
- 文件头导入 `DAILY_ADVICE_END`、`DAILY_ADVICE_START`、`_advice_change_and_amount`、`_parse_conditions`、`_table_to_series`、`_write_block`、`build_advice_by_code`、`render_backtest_html` 和 `render_daily_advice_block`；辅助函数 `_daily_frame` 用收盘价列表构造日期从 2020-01-01 开始的日度 frame。
- 较早的测试解析 399006 的实时建议，检查 amount 和 multiplier，并验证 `ma200` 长度和 lookback 语义。
- 2026-12-08，测试文件更新为导入 `build_advice_by_date`，重命名旧的 hop1 测试使其不会被收集，并在初次编辑因 reversible escapes 失败后追加基于日期和 HTML-hook 的新断言。
- 计划要求对 `build_advice_by_date` 测试首日、lookback 不足、双创指数与非双创指数，以及日期键格式。

## 验证
- 2026-12-08，`pytest` 报告 21 个测试通过，并在 `backtest_html.py:588` 因无效转义序列出现一个 DeprecationWarning。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "code_file",
  "name": "test_backtest_html",
  "source_extraction_id": "d617b639fad84382a516af21d0e9c9c4",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "code_file",
  "name": "test_backtest_html",
  "source_extraction_id": "d617b639fad84382a516af21d0e9c9c4",
  "version": 1,
  "memory_type": "entities"
}
-->