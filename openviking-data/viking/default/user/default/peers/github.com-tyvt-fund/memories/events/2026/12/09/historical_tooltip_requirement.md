# Summary
The user required chart hover on historical trading day D to show D-day real indicator readings using each index's own criteria, D-day criteria pass/status details, D-day change percentage, and D-day dual-innovation multiplier only for 399006/000688; dividend and US indexes have no multiplier row. The earlier hop4 behavior of echoing today's values was rejected.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=github.com-tyvt-fund]**: ...**未完成项仅剩第 6 项「前端验证门 + 提交收尾」**（截图未出、用户未确认，禁止提交）。
6 |
7 | ## 原始目标
8 | 用户原话（逐字）：
9 | 1. 「图表上面鼠标移入时，要显示当日的指标，所有指标都要显示在里面，每个指标一行」
10 | 2. 「不对，每个指数指标不一样的，不是同一套标准，而且你这个涨跌幅和现在实际上的不一样吧？美股和红利类没有倍投逻辑，只有双创有」
11 | 3. 「历史的日期要显示历史那一天的值」→「建议指标逐行 + 双创倍数历史当日的值，你现在显示的所有日期都是今天的值，没意义啊」
12 | 4. 「用的还是当前日期的指标数值，我需要展示当时的指标数值，比如那天买入了，肯定是条件都符合了，你给我看今天不符合的，没意义」
13 | - **验收口径**：hover 历史交易日 D 显示 D 日真实指标读数（各指数不同）+ D 日达标状态（买入日显示当时条件符合）+ D 日涨跌幅 + D 日双创倍数（仅 399006/000688，红利/美股无倍数行）。...

<!-- MEMORY_FIELDS
{
  "event_name": "historical_tooltip_requirement",
  "goal": "Define tooltip data",
  "summary": "The user required chart hover on historical trading day D to show D-day real indicator readings using each index's own criteria, D-day criteria pass/status details, D-day change percentage, and D-day dual-innovation multiplier only for 399006/000688; dividend and US indexes have no multiplier row. The earlier hop4 behavior of echoing today's values was rejected.",
  "ranges": "4-6",
  "source_extraction_id": "be9591c12d3d471eac3301d13fa60c33",
  "version": 1,
  "memory_type": "events"
}
-->