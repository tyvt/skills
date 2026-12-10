# Requirement 1497（记录）
ZenTao story 1497 is an active 园区物管 requirement to push management-side public notices to the 家园区 mini-program.

## Identity
- ZenTao story id 1497; title 【园区物管】管理端公示管理推送家园区小程序公示需求说明
- Status active; product 16; latest spec version 1524

## Requirements
- After backend public notice approval, trigger a push request to the C-end.
- Deliver to 个人中心-消息 and 小区公告: push the notice to the notice list and a business system message to the message list, with business-specific jumps.
- C-end 小区公告, 社区公告, 街道公告 were merged into 公示公告; filtering by business type and notice date was added.
- 维修资金 uses the 维修申请 dimension while 公示公告 links 维修项目; confirmed rule: current user's related 维修项目's related 维修申请, with a popup if multiple exist.

## Status and Notes
- 2026-12-07 comment by llh: filtering implemented (frontend hidden); push-after-approval and related C-end items still unimplemented.
- Budget and final-account maintenance fund notice jumps were pending product confirmation (2026-11-24 comment).
- On 2026-12-08 the user asked to annotate this requirement with which backend modules and database tables need updating.

<!-- MEMORY_FIELDS
{
  "category": "requirements",
  "name": "requirement_1497",
  "source_extraction_id": "e2de986bf1ba4eb28312468c7046ec23",
  "version": 1,
  "memory_type": "entities"
}
-->