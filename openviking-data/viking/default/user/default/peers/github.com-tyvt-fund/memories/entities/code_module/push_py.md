# push.py（实体记录）


# push.py
push.py 刷新基金回测 HTML 报告的每日买卖建议面板。

## 作用
- 该定时任务原本推送到微信；现已停止，改为生成面板。
- 面板为 `trade_inception_present.html`，由每日建议卡片和历史图表共用。
- `PANEL_PATH` 由 `BACKTEST_OUTPUT_DIR` 和 `BACKTEST_TRADE_PRESENT_LABEL` 构造为 `<dir>/<label>.html`。

## 刷新
- `refresh_panel(modules=None)` 调用 `refresh_daily_advice(PANEL_PATH, modules=modules)` 并在校验后返回路径。
- 它读取 HTML；若缺少 `DAILY_ADVICE_START` 或 `DAILY_ADVICE_END`、没有建议标记，或出现 `生成失败`，则抛出 `RuntimeError`。
- 可接受的建议标记为 `advice-card`、`advice-card-host` 或 `DAILY_ADVICE_BY_CODE`。

## CLI
- `main` 使用 argparse，参数为 `-m`/`--module`，选项来自 `report.MODULE_CHOICES` 的追加，包括 `dividend`、`cn_broad`、`cyb`、`us` 和 `all`。
- 失败时打印异常并返回 1；成功时打印刷新后的路径并返回 0。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "code_module",
  "name": "push_py",
  "source_extraction_id": "5f929588a4984ffe9767b741e3aaa2bf",
  "version": 1,
  "memory_type": "entities"
}
-->