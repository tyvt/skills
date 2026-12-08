# Summary
On 2026-12-06 the B rules were locked: a short percentile gate using the panel 0-100 percentile scale and per-index differentiated drawdown ladders using the pct_below_high 0-1 decimal scale.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=github.com-tyvt-fund]**: ...178 | SPREAD_PERCENTILE_MIN_DAYS = DIVIDEND_SPREAD_PERCENTILE_MIN_DAYS
179 |
180 |
181 | # --- B 规则：短分位闸门 + 按指数差异化回撤加码（2026-12-06 锁定）---
182 | # 闸门阈值用面板 0-100 分位尺度；回撤阶梯用 pct_below_high 的 0-1 小数尺度。
183 | DIVIDEND_B_STOP_SPREAD_PCT_FLOOR = _env_float_any(...

<!-- MEMORY_FIELDS
{
  "event_name": "b_rules_locked",
  "goal": "Lock B trading rules",
  "summary": "On 2026-12-06 the B rules were locked: a short percentile gate using the panel 0-100 percentile scale and per-index differentiated drawdown ladders using the pct_below_high 0-1 decimal scale.",
  "ranges": "41-42",
  "source_extraction_id": "56e31e18d86749d6be300937ef3caca0",
  "version": 1,
  "memory_type": "events"
}
-->