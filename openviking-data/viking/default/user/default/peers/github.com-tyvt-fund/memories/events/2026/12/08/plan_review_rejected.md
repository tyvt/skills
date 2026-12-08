# Summary
On 2026-12-08, plan_review rejected the plan fund/20261208-1455-chart-tooltip-historical-daily-metrics.md (version 1) with score 68/100 by auto/hy4flash-free. The P0 blocker was that the plan did not list render_backtest_html caller changes and the parameter-passing chain, so advice_by_date cannot enter render and ADVICE_BY_DATE will not be generated, causing feature failure. P1 issues: first trading day has no D-1, insufficient lookback, and unclear historical input/default rules for PEG and percentile details; and recompute logic planned to be reimplemented in backtest_html.py instead of reusing or extracting _recompute_meta and changeMultiplierFromPct public logic, risking historical drift. Suggestions: add callers such as backtest.py to construct advice_by_date and pass it to render_backtest_html; extract shared Python recompute functions and constants; add boundary tests for first day, insufficient lookback, no data, dual-creation/non-dual-creation, and date format consistency. Only the P0 item must be fixed to pass; P1/P2 may be handled during implementation.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=github.com-tyvt-fund]**: {"plan_key":"fund/20261208-1455-chart-tooltip-historical-daily-metrics.md","approved_sha256":"2f93cc457ba04370edb1096852a0ebb86bd81fbdbfa564801188d0f580d54802","approved_version":1,"verdict":"reject"}
## 计划审核结果：❌ REJECT（打回修改）
- 评分：68/100
- 审核模型：auto/hy4flash-free

- P0 阻断项：1 个

### 问题（issues）
1. [P0] 未列出 render_backtest_html 调用方改造/传参链路；生成 HTML 时 advice_by_date 无法进入 render，ADVICE_BY_DATE 不会生成或参数缺失，功能落地失败。
2. [P1] 首个交易日无 D-1、lookback 不足、PEG/分位类 detail 的历史输入与缺省口径未明确，可能导致部分 D 日生成失败或读数不一致。（灰区，待人确认）
3. [P1] 重算口径拟在 backtest_html.py 中重新实现，未要求复用/抽取 _recompute_meta 与 changeMultiplierFromPct 的公共逻辑，存在历史口径漂移风险。

### 修改建议（suggestions）
1. 补充 backtest.py 等调用点：构造 advice_by_date 并传入 render_backtest_html。
2. 抽取 Python 重算公共函数/常量，复用 changeMultiplierFromPct 和 recompute detail 口径。
3. 补边界测试：首日、lookback不足、无数据、双创/非双创、日期格式一致。

> 审核未通过：仅需修 P0 项即可通过，P1/P2 可在实施中处理。修完重新送审。

[Tokens] Prompt: 1760, Completion: 3424

<!-- MEMORY_FIELDS
{
  "event_name": "plan_review_rejected",
  "goal": "Record plan review rejection",
  "summary": "On 2026-12-08, plan_review rejected the plan fund/20261208-1455-chart-tooltip-historical-daily-metrics.md (version 1) with score 68/100 by auto/hy4flash-free. The P0 blocker was that the plan did not list render_backtest_html caller changes and the parameter-passing chain, so advice_by_date cannot enter render and ADVICE_BY_DATE will not be generated, causing feature failure. P1 issues: first trading day has no D-1, insufficient lookback, and unclear historical input/default rules for PEG and percentile details; and recompute logic planned to be reimplemented in backtest_html.py instead of reusing or extracting _recompute_meta and changeMultiplierFromPct public logic, risking historical drift. Suggestions: add callers such as backtest.py to construct advice_by_date and pass it to render_backtest_html; extract shared Python recompute functions and constants; add boundary tests for first day, insufficient lookback, no data, dual-creation/non-dual-creation, and date format consistency. Only the P0 item must be fixed to pass; P1/P2 may be handled during implementation.",
  "ranges": "23-28",
  "source_extraction_id": "80fc09684e21449d9136d7c0f895c034",
  "version": 1,
  "memory_type": "events"
}
-->