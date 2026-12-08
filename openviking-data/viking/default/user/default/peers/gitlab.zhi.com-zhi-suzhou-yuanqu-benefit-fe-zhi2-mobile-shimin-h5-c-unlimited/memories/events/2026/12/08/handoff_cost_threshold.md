# Summary
On 2026-12-08, the zt1497 deep-link chain reached hop20 because cumulative equivalent cost was 1.01M, above the mid 1.00M handoff threshold, and section 4 remained non-empty; maxHops stayed unset instead of using a last-hop label.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...2 |
3 | ## 交接原因与阈值证据
4 | - `[handoff-required]` 本会话累计等效成本 1.01M 越过自动交接档位 mid（1.00M），强制交接。
5 | - 用户第二轮验证门给出 custom 质疑（未判通过）：`selectHousePage?complexId=156` 能查出一条数据、关联 10 个维修申请，问"这些数据不能用吗？"——本会话刚开查即触顶，未完成项非空 → 必须排下一跳，不停链。
6 | - maxHops 说明：依 AGENTS.md P0，本链 **maxHops=不设**（禁标最后一跳、schedule prompt 禁带 maxHops），优先于 skill 默认 10 与注入的 10。
7 |
8 | ## 原始目标...

<!-- MEMORY_FIELDS
{
  "event_name": "handoff_cost_threshold",
  "goal": "record hop handoff",
  "summary": "On 2026-12-08, the zt1497 deep-link chain reached hop20 because cumulative equivalent cost was 1.01M, above the mid 1.00M handoff threshold, and section 4 remained non-empty; maxHops stayed unset instead of using a last-hop label.",
  "ranges": "7-9",
  "source_extraction_id": "607894f853b14917bfb3efb737db2f55",
  "version": 1,
  "memory_type": "events"
}
-->