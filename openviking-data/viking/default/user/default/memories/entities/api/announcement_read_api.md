# 记录 Announcement Read API（记录）

---
audit_status: valid
last_checked: 2026-12-10T15:03:49+08:00
verdict_note: 抽检-具体file-line证据核对一致(spot-check SysMsgVo无readFlag/flood-token-v1@request.ts-208等),无隐私泄露/测试垃圾/幻觉
---
# Announcement Read API
Finding about the park H5 `/property/msg/read` signing issue and related backend probes on 2026-12-08.

## Signing Issue
- On 2026-12-08, `announcementRead` posted an array body to `/property/msg/read`; `src/api/index.js:40-90` signed only object/string bodies, so the array was serialized as `{"0":"..."}` but signed with empty params and the gateway returned 500 `签名校验失败`.
- Direct probes signed with flattened `0=...` changed the 500 to 404, while object-style `msgIds=...` signing still returned 500.

## Backend Probes
- Signed-token probes returned HTTP 500 "缺少签名参数" for `/api/v2.0/msg/addFinishedMsg`, `/api/v2.0/system/msg/addFinishedMsg` and `/api/v2.0/property/msg/addFinishedMsg`.
- These paths reach the backend but require signature parameters before an announcement with a deep link can be constructed.

<!-- MEMORY_FIELDS
{
  "category": "api",
  "name": "announcement_read_api",
  "source_extraction_ids": [
    "607894f853b14917bfb3efb737db2f55",
    "a43dadf8eea14218871cd4a86c4131e6"
  ],
  "version": 1,
  "memory_type": "entities"
}
-->