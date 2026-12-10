# backtest html.py（实体记录）
backtest_html.py 是 fund 仓库中的 Python 模块，用于生成带有图表的自包含回测 HTML，并在保留图表数据的同时只刷新 daily-advice 区块。

## 实现
- 位于 `D:\repository\fund\backtest_html.py`；导入 `json`、`os`、`re`、`tempfile`、`date`/`datetime`、`escape`、`Path`、`pandas as pd`，以及 `BUY_AMOUNT_CHANGE_MAX_MULT`、`BUY_AMOUNT_CHANGE_MIN_MULT`、`BUY_AMOUNT_CHANGE_SENSITIVITY`、`BUY_AMOUNT_DEFAULT`。
- 它生成一个自包含的 HTML 折线图，包含收盘价趋势、买入/卖出标记和时间范围筛选；没有 payload 时生成最小 HTML，包含建议区块、`_DAILY_ADVICE_CSS` 和一条无图表数据的消息。
- `render_backtest_html(title, daily_tables, *, start_date=None, end_date=None, subtitle="", return_pct_by_code=None, daily_sections=None) -> str` 构建 `payload = build_chart_payload(daily_tables)`，用 `sort_codes_by_return` 对代码排序，推导出排序后的 `all_dates`，使用 `date.today()` 作为回退，并用 `json.dumps(payload, ensure_ascii=False)` 序列化 `data_json`。
- `DAILY_ADVICE_START` 是 `<!--DAILY_ADVICE_START-->`，`DAILY_ADVICE_END` 是 `<!--DAILY_ADVICE_END-->`；CSS 覆盖 `#daily-advice` 卡片、信号状态、条件行和 tooltip 细节。
- `render_backtest_html` 从 `web/` 读取 `advice_engine.js` 和 `chart_canvas.js`，以注入生成的 HTML。

## 保存与刷新
- `save_backtest_html(path, title, daily_tables, *, start_date=None, end_date=None, subtitle="", return_pct_by_code=None, daily_sections=None) -> str` 写入 HTML 并返回路径；当 `daily_sections` 为 None 且目标文件存在时，它会复用由 `_DAILY_ADVICE_RE` 找到的现有区块，以保持重写幂等。
- 否则，它根据 `daily_sections` 渲染每日建议，调用 `render_backtest_html(...)`，替换占位符，创建父目录，并以 UTF-8 写入。
- `_DAILY_ADVICE_RE` 使用 `re.DOTALL` 匹配标记之间的区域。
- `_write_block(target, block, *, strict, original=None)` 替换一个标记区块，在没有标记时按锚点插入，并在存在多个标记时中止；多个标记区块会导致 RuntimeError 并阻止写入。
- `refresh_daily_advice(path, modules=None, *, generate=None)` 重新生成 sections，渲染区块，根据 `build_advice_by_code(sections)` 写入 advice sidecar，使用原始文本替换区块，并返回目标路径；它面向需要可观察失败和原子写入的定时刷新场景。
- 如果省略 `generate`，`refresh_daily_advice` 会从 `report` 导入 `generate_reports`，并以 `modules` 或 `["all"]` 调用它；生成失败时，它会渲染错误区块，以 `strict=False` 写入，并重新抛出异常。
- 调用链仍然是 `backtest_trade_signals.py:1387 save_result(daily_tables=...)` 到 `save_result` L1294-1313，再到 `save_backtest_html` L1232，最后到 `render_backtest_html` L396。

## 建议区块与内联
- `render_daily_advice_block(sections=None, generated_at=None, error=None)` 位于 L190-218，通过 `json.dumps(..., ensure_ascii=False)` 从 `build_inline_payload(sections)` 注入 `window.__ADVICE_INLINE__`，并对 `</` 进行转义；它渲染 `<div id="advice-card-host"></div>` 和 `<p id="advice-live-line" class="advice-live">`。
- 该区块在成功时调用 `window.syncAdviceCard()`，失败时显示转义后的错误；在没有建议数据段时显示空状态/待刷新消息，提示读者运行 `push.py`。
- `write_advice_sidecar(html_path, by_code, generated_at=None)` 写入一个 `advice_history.sqlite` sidecar，其中包含 `generatedAt` 和 `byCode`。
- `_advice_change_and_amount(section)` 从报告文本中解析实时涨跌幅，并使用 `buy_amount_change.change_multiplier` 和 `config.BUY_AMOUNT_DEFAULT` 计算乘数和金额。

<!-- MEMORY_FIELDS
{
  "category": "code_module",
  "name": "backtest_html_py",
  "peer_id": "github.com-tyvt-fund",
  "source_extraction_ids": [
    "2bad360c24cf4e58ab82b7dbffc46037",
    "90e429f55a9b48059dfbcf02caa6e214"
  ],
  "source_extraction_id": "d617b639fad84382a516af21d0e9c9c4",
  "version": 5,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "category": "code_module",
  "name": "backtest_html_py",
  "peer_id": "github.com-tyvt-fund",
  "source_extraction_ids": [
    "2bad360c24cf4e58ab82b7dbffc46037",
    "90e429f55a9b48059dfbcf02caa6e214"
  ],
  "source_extraction_id": "d617b639fad84382a516af21d0e9c9c4",
  "version": 5,
  "memory_type": "entities"
}
-->