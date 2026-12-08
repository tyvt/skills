# Summary
On 2026-12-08, after the intraday warning code changes were committed, HTML artifacts were not regenerated; the user reported not seeing intraday warnings on the panel, and the panel HTML contained 0 occurrences of 盘中预警.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=github.com-tyvt-fund]**: HTML重新生成了吗？我在面板上没看到
**assistant [peer=github.com-tyvt-fund]**: 没有。我只改了 Python 源码并跑了 pytest，没有重新生成任何 HTML 产物。这也正是记忆里反复出现的「stale_html_product」问题：代码改完后，已有的 HTML 不会自动更新。我先确认这套产物具体由哪个入口生成。
...
**assistant [peer=github.com-tyvt-fund]**: 确认：HTML 里 0 处 `盘中预警`。现在我需要确认，这套 HTML 的生成走的是哪条路径：是 `backtest_trade_signals.py`（网页面板）还是 `backtest_buy_signals.py`。

<!-- MEMORY_FIELDS
{
  "event_name": "html_refresh_skipped",
  "goal": "Report stale HTML panel",
  "summary": "On 2026-12-08, after the intraday warning code changes were committed, HTML artifacts were not regenerated; the user reported not seeing intraday warnings on the panel, and the panel HTML contained 0 occurrences of 盘中预警.",
  "ranges": "61-62,81",
  "source_extraction_id": "02e38991bff94ccda058a04d4b3b3d4e",
  "version": 1,
  "memory_type": "events"
}
-->