# Owner Committee Candidate Count Refactor (Story 1596)（记录）
Story 1596 is a three-end development requirement on branch develop/v2.6.2 that splits owner-committee candidate counts into minimum and maximum values.

## Scope
- Backend: estate-manage.
- G end: Wuxi Xishan V2.
- C end: Wuxi Xishan Owner Decision H5, located at D:\repository\无锡锡山业主决策H5.

## Changes
- Split the committee count into separate min and max fields.
- Add validation for the count fields.
- Make the filing view read-only.
- Display a count interval on the C end.

## Acceptance
- Requires real-device frontend screenshots and user confirmation before any commit, push, or ZenTao update.
- The user explicitly instructed not to handle commit, push, or ZenTao for now.

## Targets
- C-end test account: 13251776788.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhishu-estate-manage",
  "category": "development_requirement",
  "name": "requirement_1596",
  "source_extraction_id": "b6dbfe4d7ea14f119b2a4e9f3746100b",
  "version": 1,
  "memory_type": "entities"
}
-->