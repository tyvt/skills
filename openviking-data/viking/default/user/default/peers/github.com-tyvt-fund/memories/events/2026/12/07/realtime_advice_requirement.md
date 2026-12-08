# Summary
On 2026-12-07, the user selected that both recommended amounts and buy/sell signals must reflect real-time prices during trading hours, with accurate signals.
# 2026-12-07 (Monday) ChatLog:
**assistant [peer=github.com-tyvt-fund]**: 短答：**纯前端只能改「价格与买入金额」，改不了「买入/卖出信号本身」。**

依据（刚核对的代码事实）：

- 前端每 5 秒 `liveRefresh()` 只做三件事：拉腾讯实时价 → 更新 `changePct/mult/amount`（越跌越买金额）→ 刷新价格行（`backtest_html.py:1101-1151`）。信号 `signal` 和条件清单（利差分位、PE 分位、回撤加码、趋势熔断…）来自 `DAILY_ADVICE_BY_CODE`，是后端 00:00 定时任务算好写死进 `trade_inception_present_advice.json` 的。
- 前端只有「一个实时价 + 昨收」，没有历史序列，无法重算那些分位/均线/近 N 日低点条件，所以 `买入/卖出/观望` 判定纯前端无法刷新。
- 后端其实已支持实时价：`generate_reports` 会 `fetch_live_quotes()` 再 `maybe_apply_live()` 用实时价重算价格类条件（`report.py:166`、`live_snapshot.py:101`）。只是定时任务在 00:00 跑，那时没有实时价，才回退昨收。

所以：
- 若"推荐"指**买入金额/点位** → 交易时段内已是实时价，基本无需改（可能只需把集合竞价段纳入）。
- 若"推荐"指**买卖信号本身** → 必须让后端在交易时段带实时价重跑一次生成，前端做不到。

你选的窗口是"全天交易时段"，而当前 `isTradingTime()` 已是这个范围。请确认"推荐"指哪一层，我再定方案：
**user [peer=github.com-tyvt-fund]**: {"answers":[{"id":"what_is_recommend","selected":["两者都要，且信号要准"]}]}

<!-- MEMORY_FIELDS
{
  "event_name": "realtime_advice_requirement",
  "goal": "Require realtime advice",
  "summary": "On 2026-12-07, the user selected that both recommended amounts and buy/sell signals must reflect real-time prices during trading hours, with accurate signals.",
  "ranges": "35-36",
  "source_extraction_id": "770b9989b8494fd69d7ccb4a35e35f92",
  "version": 1,
  "memory_type": "events"
}
-->