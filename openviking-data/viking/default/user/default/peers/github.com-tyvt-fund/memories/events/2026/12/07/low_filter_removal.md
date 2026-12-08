# Summary
A 2026-12-05 full-window A/B3 backtest concluded that removing the near-90-day low filter for H30269 and 000922 added 128 and 170 buys, worsened maximum drawdown by only 0.71pp and 0.14pp, and improved the discount rate plus the triggered/non-triggered gap; both indices were set to `buy_max_above_low_pct=None` while the PE percentile cap, 252-day high drawdown threshold, and A/B1 spread percentile remained unchanged.
# 2026-12-07 (Monday) ChatLog:
**user [peer=github.com-tyvt-fund]**: ...121 |     "buy_mid_range_max_above_low_pct": BUY_MID_RANGE_MAX_ABOVE_LOW_PCT,
122 | }
123 |
124 | # A/B3（2026-12-05 全窗口回测）结论：移除近90日低点对 H30269/000922 属冗余条件——
125 | # 买入 +128/+170，最大回撤仅恶化 0.71pp/0.14pp，折价率与触发-非触发差均不降反升，
126 | # 故这两只底仓指数设为 None（price_position_ok 恒 True，等效移除低点过滤）。
127 | # 注意：PE 分位上限、近252日高点回撤门槛、A/B1 利差历史分位均保持不变。
128 | _DIVIDEND_PER_INDEX_DEFAULTS = {
129 |     "H30269": {
130 |         "buy_spread_percentile_min": 40,
131 |         "buy_pe_percentile_max": 74,
132 |         "buy_max_above_low_pct": None,
133 |         "buy_min_drawdown_from_high_pct": 0.10,
134 |     },
135 |     # 000922：首期复用 H30269 四项，待单独回测微调
136 |     "000922": {
137 |         "buy_spread_percentile_min": 40,
138 |         "buy_pe_percentile_max": 74,
139 |         "buy_max_above_low_pct": None,
140 |         "buy_min_drawdown_from_high_pct": 0.10,
141 |     },
142 |     # 930955：首期复用 000922 四项，待单独回测微调
143 |     "930955": {
144 |         "buy_spread_percentile_min": 40,
145 |         "buy_pe_percentile_max": 74,
146 |         "buy_max_above_low_pct": None,
147 |         "buy_min_drawdown_from_high_pct": 0.10,...

<!-- MEMORY_FIELDS
{
  "event_name": "low_filter_removal",
  "goal": "Record backtest conclusion",
  "summary": "A 2026-12-05 full-window A/B3 backtest concluded that removing the near-90-day low filter for H30269 and 000922 added 128 and 170 buys, worsened maximum drawdown by only 0.71pp and 0.14pp, and improved the discount rate plus the triggered/non-triggered gap; both indices were set to `buy_max_above_low_pct=None` while the PE percentile cap, 252-day high drawdown threshold, and A/B1 spread percentile remained unchanged.",
  "ranges": "26-34",
  "source_extraction_id": "bb4884433d5641f0a0b3923d120b27a3",
  "version": 1,
  "memory_type": "events"
}
-->