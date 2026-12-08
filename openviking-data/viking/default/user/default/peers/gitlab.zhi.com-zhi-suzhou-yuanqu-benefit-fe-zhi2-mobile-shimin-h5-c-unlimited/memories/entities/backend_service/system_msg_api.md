# System Msg Announcement API
The system service announcement API is reachable through the C-side gateway, but write operations are blocked by publish permissions.

## Endpoints
- GET /api/v2.0/system/msg/page through the C-side gateway returns HTTP 200 with 2536 real announcements.
- POST /api/v2.0/system/msg (SysMsgController.add) accepts and validates the request body successfully.

## Permission Blocker
- On 2026-12-08 the POST returned HTTP 403 "no publish permission" because the C-side token (userId=157) lacks G-side `system:msg:add` permission.
- Publishing requires a G-side token that has `system:msg:add` permission.

## Announcement Body
- The constructed body used msgUrl=/pages_sinking_fund/apply-list?projectId=64162&stage=Y, sourceType=maintenance, sourceId=64162, and a base64 msgContent.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited",
  "category": "backend_service",
  "name": "system_msg_api",
  "source_extraction_id": "2cf39149aaa74997bd6117694e12c9f4",
  "version": 1,
  "memory_type": "entities"
}
-->