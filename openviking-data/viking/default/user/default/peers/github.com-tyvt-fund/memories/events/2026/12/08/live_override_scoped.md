# Summary
On 2026-12-08, the assistant updated core.py so real-time price override is restored only for non-B mode, because the old non-B mode needs to keep its own real-time price recalculation. The user confirmed the file update, and all 115 tests still passed.
# 2026-12-08 (Tuesday) ChatLog:
**assistant [peer=github.com-tyvt-fund]**: 旧模式需要保留其自身的实时价重算，因此只对非 B 模式恢复实时覆盖。
**user [peer=github.com-tyvt-fund]**: The file D:\repository\fund\core.py has been updated successfully.
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
........................................................................ [ 62%]
...........................................                              [100%]
115 passed in 0.77s

[exit code: 0]

<!-- MEMORY_FIELDS
{
  "event_name": "live_override_scoped",
  "goal": "Limit live override scope",
  "summary": "On 2026-12-08, the assistant updated core.py so real-time price override is restored only for non-B mode, because the old non-B mode needs to keep its own real-time price recalculation. The user confirmed the file update, and all 115 tests still passed.",
  "ranges": "121-125",
  "source_extraction_id": "ea5839cc127341e39879a8d492db8b8c",
  "version": 1,
  "memory_type": "events"
}
-->