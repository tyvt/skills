# Summary
On 2026-12-07, the assistant updated `scripts/ablation_b_gate.py` to add the repository root to `sys.path` so the subprocess worker could import root-level modules such as `backtest_buy_signals`.
# 2026-12-07 (Monday) ChatLog:
**assistant [peer=github.com-tyvt-fund]**: 子进程 cwd 不对：`sys.path[0]` 是 `scripts/` 而非仓库根，导致找不到根模块。修复——把仓库根加入 sys.path。
**user [peer=github.com-tyvt-fund]**: The file D:\repository\fund\scripts\ablation_b_gate.py has been updated successfully.

<!-- MEMORY_FIELDS
{
  "event_name": "import_path_fixed",
  "goal": "Fix subprocess import path",
  "summary": "On 2026-12-07, the assistant updated `scripts/ablation_b_gate.py` to add the repository root to `sys.path` so the subprocess worker could import root-level modules such as `backtest_buy_signals`.",
  "ranges": "91-92",
  "source_extraction_id": "abc5c9ba08c24edea1cc2bd2de3e0b05",
  "version": 1,
  "memory_type": "events"
}
-->