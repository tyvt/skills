# Chart Metrics Plan
The approved plan for historical daily advice metrics in fund backtest charts is the sole authoritative implementation plan.

## Approval
- Sole authoritative plan: `D:/plan/fund/20261208-1455-chart-tooltip-historical-daily-metrics.md`; status=approved; human_confirmed=true; version=2; approved_sha256=`de53b2459df94e386589b1680040b06994ba110105200436bd31f231c9148bc4`.
- plan_review round 1 was rejected for missing call-chain parameter passing.
- After adding "compute inside render using daily_tables + __ADVICE_INLINE__, caller signature unchanged", plan_review round 2 passed 84/100 with P0=0.
- The user chose "confirm implementation" in ask_user_question.
- Direct implementation is allowed; rewriting the plan, rerunning plan_review, or re-asking standards is forbidden because ask-guard blocks it; dsh-plan-gate should allow.

## Constraints
- The hop1 "today realtime card" standard is obsolete.
- Using `getCurrentCard()` with no date parameter for historical-day metrics is forbidden.
- Old evidence images and the old plan sha are obsolete.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "tech_doc",
  "name": "chart_metrics_plan",
  "source_extraction_id": "d617b639fad84382a516af21d0e9c9c4",
  "version": 1,
  "memory_type": "entities"
}
-->