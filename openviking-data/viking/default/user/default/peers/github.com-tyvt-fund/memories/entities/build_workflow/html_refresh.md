
# HTML 刷新工作流
HTML 刷新工作流从 Python 回测输出重新生成交易面板 HTML 产物。

## 入口
- `backtest_html.py:1190 save_backtest_html`（由 `backtest_buy_signals.py:1332`、`backtest_trade_signals.py:1307` 调用），`backtest_html.py:416` 读取 `web/advice_engine.js`，`backtest_html.py:211 refresh_daily_advice` 只刷新每日建议块，`push.py:19 refresh_panel`。
- 通过 `python push.py` 刷新，而不是 `python backtest_trade_signals.py`（后者会复用旧的 `DAILY_ADVICE` 块）；`DAILY_ADVICE_BY_CODE` 从未声明，`syncAdviceCard`/`refreshAdviceSidecar` 是死代码；`file://` 会阻止 sidecar 抓取，改用本地 HTTP 服务。

## 陈旧问题
- Python 改动后 HTML 产物不会自动更新（反复出现的 HTML 陈旧问题）；2026-12-08 改动后，面板 HTML 中 `盘中预警` 出现 0 次，直到刷新为止。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "build_workflow",
  "name": "html_refresh",
  "source_extraction_id": "5f525b22d87344c29df159da8e92b6d5",
  "version": 1,
  "memory_type": "entities"
}
-->