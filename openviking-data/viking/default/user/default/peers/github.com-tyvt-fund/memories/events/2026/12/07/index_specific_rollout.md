# Summary
On 2026-12-07, the user instructed direct implementation of differentiated handling for the two indices, following the conclusion that sell behavior should differ between 399006 and 000688; the work had not been completed in this conversation.
# 2026-12-07 (Monday) ChatLog:
**user [peer=github.com-tyvt-fund]**: 针对两个指数的分化处理（直接落地），用月频数据跑一下双层止盈，验证逻辑是否成立。买入端与展示层的清理（安全动作）
只把 ma_slope_pct / below_ma 从HTML 展示层拿掉，不要让界面看起来很乱，但保留快照字段。

CYB_BUY_MID_RANGE_* 绝对不能碰，那是核心闸门的一部分。
**assistant [peer=github.com-tyvt-fund]**: 明白了。我会按优先级推进：先用月频数据验证双层止盈，再处理展示层清理。先摸清现有报告结构。

<!-- MEMORY_FIELDS
{
  "event_name": "index_specific_rollout",
  "goal": "Apply index-specific plan",
  "summary": "On 2026-12-07, the user instructed direct implementation of differentiated handling for the two indices, following the conclusion that sell behavior should differ between 399006 and 000688; the work had not been completed in this conversation.",
  "ranges": "133-134",
  "source_extraction_id": "8f5cac3b9b344d9db417ecad95d7c934",
  "version": 1,
  "memory_type": "events"
}
-->