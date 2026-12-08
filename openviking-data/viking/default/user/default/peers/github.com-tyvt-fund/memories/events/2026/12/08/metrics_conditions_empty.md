# Summary
On 2026-12-08, generated `ADVICE_BY_DATE` had `conditions=[]` for H30269 (2901 days), 000922 (2900), 930955 (2332), 000688 (1548, mult 1.0), 399006 (2898, mult 1.2252039855774313), NDX (3000), and SPX (3000); the 399006 2026-12-07 row also had `conditions=[]`, `changePct` -0.022520398557743126, and `mult` 1.2252039855774313, which was treated as a core correctness regression because acceptance required one metric row per indicator.
# 2026-12-08 (Tuesday) ChatLog:
**assistant [peer=github.com-tyvt-fund]**: `conditions` 为空是核心正确性问题（验收要求逐指标行）。必须查清 399006 等指数是否有条件数据，以及 `inline_by_code` 来源。
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
H30269 days 2901 conds 0 mult None
000922 days 2900 conds 0 mult None
930955 days 2332 conds 0 mult None
000688 days 1548 conds 0 mult 1.0
399006 days 2898 conds 0 mult 1.2252039855774313
NDX days 3000 conds 0 mult None
SPX days 3000 conds 0 mult None
--- 399006 last row ---
2026-12-07 {"changePct": -0.022520398557743126, "conditions": [], "mult": 1.2252039855774313}

[exit code: 0]
**assistant [peer=github.com-tyvt-fund]**: `conditions` 全空是核心回归（验收要求每指标一行）。根因可能是 `daily_sections` 未传入。查调用链 `save_backtest_html`。

<!-- MEMORY_FIELDS
{
  "event_name": "metrics_conditions_empty",
  "goal": "Investigate empty tooltip metrics",
  "summary": "On 2026-12-08, generated `ADVICE_BY_DATE` had `conditions=[]` for H30269 (2901 days), 000922 (2900), 930955 (2332), 000688 (1548, mult 1.0), 399006 (2898, mult 1.2252039855774313), NDX (3000), and SPX (3000); the 399006 2026-12-07 row also had `conditions=[]`, `changePct` -0.022520398557743126, and `mult` 1.2252039855774313, which was treated as a core correctness regression because acceptance required one metric row per indicator.",
  "ranges": "81-86",
  "source_extraction_id": "d617b639fad84382a516af21d0e9c9c4",
  "version": 1,
  "memory_type": "events"
}
-->