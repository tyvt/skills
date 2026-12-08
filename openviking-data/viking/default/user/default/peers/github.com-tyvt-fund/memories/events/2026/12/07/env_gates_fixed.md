# Summary
On 2026-12-07, the ablation preflight rejected CN_BROAD_000688_BUY_PEG_HIST_MAX because index 000688 has no PEG gate; the shared environment variables were changed to be specified separately per index to match each index's actual gates, after which preflight passed all 17 checks with 12 cases and 4 quick cases.
# 2026-12-07 (Monday) ChatLog:
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
preflight: 000688 ��ʶ�� env ��׺ BUY_PEG_HIST_MAX

[exit code: 0]
**assistant [peer=github.com-tyvt-fund]**: 预检正确拒绝了 `CN_BROAD_000688_BUY_PEG_HIST_MAX`：000688 没有 PEG 闸门。我要把共享环境变量改成按指数分别指定，让它们符合各指数实际使用的闸门。
**user [peer=github.com-tyvt-fund]**: The file D:\repository\fund\scripts\ablation_cyb_dual.py has been updated successfully.
**user [peer=github.com-tyvt-fund]**: The file D:\repository\fund\scripts\ablation_cyb_dual.py has been updated successfully.
**user [peer=github.com-tyvt-fund]**: The file D:\repository\fund\scripts\ablation_cyb_dual.py has been updated successfully.
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
preflight: 17
cases: 12 quick: 4

[exit code: 0]

<!-- MEMORY_FIELDS
{
  "event_name": "env_gates_fixed",
  "goal": "Fix per-index environment gates",
  "summary": "On 2026-12-07, the ablation preflight rejected CN_BROAD_000688_BUY_PEG_HIST_MAX because index 000688 has no PEG gate; the shared environment variables were changed to be specified separately per index to match each index's actual gates, after which preflight passed all 17 checks with 12 cases and 4 quick cases.",
  "ranges": "14-22",
  "source_extraction_id": "968cb1fcf3504d3aa34abd669bbd3bae",
  "version": 1,
  "memory_type": "events"
}
-->