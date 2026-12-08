# Summary
On 2026-12-07, the user chose to first supplement NAV-level drawdown verification before acting on the PE sell-threshold recommendation. This was needed because the reported max_drawdown_pct was invariant to the sell rule and could not validate the drawdown target (about -15%, as the assistant summarized); NAV-level drawdown using the CapitalTracker basis is required instead. The assistant began reading CapitalTracker to check whether it already exposes a strategy-level drawdown.
# 2026-12-07 (Monday) ChatLog:
**user [peer=github.com-tyvt-fund]**: {"answers":[{"id":"next","selected":["先补 NAV 级回撤验证"]}]}
**assistant [peer=github.com-tyvt-fund]**: User chose NAV-level drawdown verification. Let me read `CapitalTracker` to see what it records and whether it already exposes a strategy-level drawdown.

<!-- MEMORY_FIELDS
{
  "event_name": "nav_drawdown_verification",
  "goal": "Verify NAV-level drawdown",
  "summary": "On 2026-12-07, the user chose to first supplement NAV-level drawdown verification before acting on the PE sell-threshold recommendation. This was needed because the reported max_drawdown_pct was invariant to the sell rule and could not validate the drawdown target (about -15%, as the assistant summarized); NAV-level drawdown using the CapitalTracker basis is required instead. The assistant began reading CapitalTracker to check whether it already exposes a strategy-level drawdown.",
  "ranges": "78-79",
  "source_extraction_id": "8ef57f90f62447fab1e85c722a4f7edd",
  "version": 1,
  "memory_type": "events"
}
-->