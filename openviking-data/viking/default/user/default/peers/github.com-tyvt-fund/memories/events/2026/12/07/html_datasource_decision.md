# Summary
On 2026-12-07 the user decided to change the fund backtest-panel advice architecture: Python would write advice data directly into the HTML file and the SQLite data source (with sql.js/wasm) would be removed; the user also chose to keep frontend recomputation. The user noted a daily scheduled task already pulls data and regenerates the HTML. The decision was made but not implemented, and a new plan was required before implementation.
# 2026-12-07 (Monday) ChatLog:
**user [peer=github.com-tyvt-fund]**: {"answers":[{"id":"data_direction","selected":[],"custom":"python直接写入到HTML，取消掉sqlite数据源"}]}
**assistant [peer=github.com-tyvt-fund]**: 明白了：**Python 直接把数据写入 HTML，取消 SQLite 数据源**。这是对已批准计划的架构变更（去掉 sql.js/wasm 和 SQLite 中间层），需要走新计划再实施。

在出计划前，有一个影响整个方案的歧义必须你定（避免计划白做）：
**user [peer=github.com-tyvt-fund]**: {"answers":[{"id":"compute_ownership","selected":["保留前端重算（推荐）"]},{"id":"timeline","selected":[],"custom":"现在有一个每日的定时任务是拉取数据，重新生成HTML的"}]}
**assistant [peer=github.com-tyvt-fund]**: 用户补充：有一个每日定时任务在做"拉数据 + 重新生成 HTML"。我需要先核实这个定时任务事实（与已停的盘中刷新任务区分），再定位代码写计划。

<!-- MEMORY_FIELDS
{
  "event_name": "html_datasource_decision",
  "goal": "Switch to inline HTML data",
  "summary": "On 2026-12-07 the user decided to change the fund backtest-panel advice architecture: Python would write advice data directly into the HTML file and the SQLite data source (with sql.js/wasm) would be removed; the user also chose to keep frontend recomputation. The user noted a daily scheduled task already pulls data and regenerates the HTML. The decision was made but not implemented, and a new plan was required before implementation.",
  "ranges": "73-76",
  "source_extraction_id": "11ef7e3ce3a24ac987af8a8d43bd8a48",
  "version": 1,
  "memory_type": "events"
}
-->