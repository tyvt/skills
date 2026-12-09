# Chart Hover Daily Metrics Handoff (Hop 6)
This entity records the 2026-12-08 fund repository P0 handoff (hop 6) and approved plan for showing real daily metrics when hovering historical trading days.

## Chain And Status
- chain_id=fund-chart-tooltip-daily-metrics; hop=6/maxHops=10; section 4 todos were non-empty and hop<10, so the chain continued.
- Handoff document `D:/plan/fund/HANDOFF-CHAIN-fund-chart-tooltip-daily-metrics-hop6-20261208-1529.md` had 9 sections; new sessions had to read section 5 chain meta first, report goal/todos first, and treat the document as authoritative over context.
- This session read the document, reported goal/todos, and prepared to read the approved plan section 3 and check the worktree.
- Equivalent cost exceeded 150k and consecutive multi-step output exceeded 3k; handoff was allowed at a clean step boundary.

## Goal And Acceptance
- Original goal, verbatim: 「图表上面鼠标移入时，要显示当日的指标，所有指标都要显示在里面，每个指标一行」「每个指数指标不一样的，不是同一套标准，美股和红利类没有倍投逻辑，只有双创有」「历史的日期要显示历史那一天的值」「我需要展示当时的指标数值，比如那天买入了，肯定是条件都符合了」.
- Acceptance: hovering historical trading day D had to show D's real metric readings (different for each index), D's pass state (buy day shows conditions met at that time), D's change percentage, and D's dual-innovation multiplier only for 399006/000688; dividend and US indices had no multiplier row.
- Three confirmed rules had to stay: each index has different metrics, dividend/US have no multiplier logic, and historical dates use that day's true values.
- The hop4 "echo today's values unchanged" rule was rejected and invalid; do not reuse it.

## Plan And Decisions
- Plan `D:/plan/fund/20261208-1522-chart-tooltip-real-daily-metrics.md` was approved and human_confirmed, approved_sha256=f1034de098acc445523c30ce0557d75c81cdab73e7476e17fb89aa5d43b8bb5c, version=1, plan_review PASS 84/100; implement directly without plan_review or human confirmation.
- Frontend validation gate: produce the chart and get user confirmation before committing; there was no Zentao link, and after confirmation commit and push without a second commit-method question.

## Todos And Pitfalls
- Plan section 3 todos: 1) add a daily criteria generator despite differing evaluator signatures; 2) add daily-table `cond_json` column and pass it through the chart payload; 3) make `build_advice_by_date` prefer daily criteria with recompute fallback; 4) run pytest and `node --check`; 5) regenerate with `python backtest.py -m trade`; 6) complete frontend validation gate, commit, and cleanup.
- Evaluator signatures differed: cn_broad had `buy_only`, cyb/us did not; dividend `is_buy_signal_row` was only bool and detail had to be assembled from the panel row, so do not pass `buy_only` uniformly.
- Data-channel gap: `build_daily_table_range` only produced date/close/buy/buy_amount; `_table_to_series` dropped other columns; `__ADVICE_INLINE__` used `basis`, not `byCode`.
- hop4 code changes were uncommitted; `agent-browser screenshot --full` loses hover tooltips, so use viewport screenshots saved to `$env:TEMP` with a timestamp and do not delete them before confirmation.
- Do not run full-repo grep or read the whole `trade_inception_present.html` (2.7MB); use narrow grep.


<!-- MEMORY_FIELDS
{
  "category": "tech_doc",
  "name": "chart_tooltip_daily_metrics_handoff",
  "source_extraction_id": "4f81b4940a734a85835018a0bb6be65e",
  "peer_id": "github.com-tyvt-fund",
  "version": 2,
  "memory_type": "entities"
}
-->