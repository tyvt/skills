# Summary
On 2026-12-07, the user explicitly instructed that `CYB_BUY_MID_RANGE_*` must not be touched because it is part of the core gate.
# 2026-12-07 (Monday) ChatLog:
**user [peer=github.com-tyvt-fund]**: 针对两个指数的分化处理（直接落地），用月频数据跑一下双层止盈，验证逻辑是否成立。买入端与展示层的清理（安全动作）
只把 ma_slope_pct / below_ma 从HTML 展示层拿掉，不要让界面看起来很乱，但保留快照字段。

CYB_BUY_MID_RANGE_* 绝对不能碰，那是核心闸门的一部分。

<!-- MEMORY_FIELDS
{
  "event_name": "mid_range_lock",
  "goal": "Protect mid-range gate",
  "summary": "On 2026-12-07, the user explicitly instructed that `CYB_BUY_MID_RANGE_*` must not be touched because it is part of the core gate.",
  "ranges": "133",
  "source_extraction_id": "8f5cac3b9b344d9db417ecad95d7c934",
  "version": 1,
  "memory_type": "events"
}
-->