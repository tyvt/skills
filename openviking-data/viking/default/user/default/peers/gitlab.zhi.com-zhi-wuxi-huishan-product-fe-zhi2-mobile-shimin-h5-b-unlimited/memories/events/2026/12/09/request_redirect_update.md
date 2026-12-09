# Summary
On 2026-12-09, request.ts in the flood consumer app was updated so handleUnauthorized uses the portal-aware redirect from usePortalNav.ts.
# 2026-12-09 (Wednesday) ChatLog:
**assistant [peer=gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited]**: Now update request.ts `handleUnauthorized` to use the portal-aware redirect (no cycle: usePortalNav doesn't import request).
**user [peer=gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited]**: The file D:\repository\苏住房防汛C端\src\utils\request.ts has been updated successfully.
...
**user [peer=gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited]**: The file D:\repository\苏住房防汛C端\src\utils\request.ts has been updated successfully.

<!-- MEMORY_FIELDS
{
  "event_name": "request_redirect_update",
  "goal": "Use portal redirect",
  "summary": "On 2026-12-09, request.ts in the flood consumer app was updated so handleUnauthorized uses the portal-aware redirect from usePortalNav.ts.",
  "ranges": "31,32,34",
  "source_extraction_id": "4145135fb8b144209d6aeebdbfe3cb92",
  "version": 1,
  "memory_type": "events"
}
-->