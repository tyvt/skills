# Summary
The user confirmed that the cleanup scope is the entire backtest-panel chain: keep all Python that generates or refreshes trade_inception_present.html, including data sync, signals, and backtest, and clean up only unrelated files.
# 2026-12-07 (Monday) ChatLog:
**user [peer=github.com-tyvt-fund]**: {"answers":[{"id":"scope_target","selected":["整个回测面板链路"]},{"id":"cleanup_mode","selected":["逐个列出候选由我确认"]}]}
**assistant [peer=github.com-tyvt-fund]**: Understood — keep the entire backtest-panel chain (all Python that generates/refreshes `trade_inception_present.html`, including data sync, signals, backtest), and clean up only what's unrelated. I'll build an import-dependency map first so the candidates I present are accurate, then confirm each one with you.

<!-- MEMORY_FIELDS
{
  "event_name": "cleanup_scope_confirmed",
  "goal": "confirm cleanup scope",
  "summary": "The user confirmed that the cleanup scope is the entire backtest-panel chain: keep all Python that generates or refreshes trade_inception_present.html, including data sync, signals, and backtest, and clean up only unrelated files.",
  "ranges": "54-55",
  "source_extraction_id": "dce4811621964957beff3165ad6f1865",
  "version": 1,
  "memory_type": "events"
}
-->