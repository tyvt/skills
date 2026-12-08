# Summary
On 2026-12-08, the user asked that investment-push signal details explain the relationship between paired threshold values, noting that 2,401.94 equals 2,183.58 multiplied by 1.10 for the 30-day low buy-ceiling rule, and requested similar notes across the report.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=github.com-tyvt-fund]**: 近30日低点
近30日低 2,183.58（买入需≤2,401.94）
这个不是很好理解，两个点位的关系是什么，统一都加一下类似的
**assistant [peer=github.com-tyvt-fund]**: The relationship is clear from the code: **2,401.94 = 2,183.58 × 1.10**, i.e. the buy ceiling is the 30-day low +10%. Let me ground the exact thresholds and format before planning.
...
**assistant [peer=github.com-tyvt-fund]**: The relationship is confirmed: **2,401.94 = 2,183.58 × 1.10** — the buy ceiling is the 30-day low raised by the config's `max_above_low_pct` (here 10%). The detail currently shows both points but never says how they're derived, which is exactly the confusion.

Let me check the recompute data flow (so the browser live-recalc doesn't strip the new note) and the plan template before drafting.

<!-- MEMORY_FIELDS
{
  "event_name": "threshold_note_request",
  "goal": "explain threshold relationships",
  "summary": "On 2026-12-08, the user asked that investment-push signal details explain the relationship between paired threshold values, noting that 2,401.94 equals 2,183.58 multiplied by 1.10 for the 30-day low buy-ceiling rule, and requested similar notes across the report.",
  "ranges": "0-1,91",
  "source_extraction_id": "396ad83f5c16441aa26041e9c9c92d9c",
  "version": 1,
  "memory_type": "events"
}
-->