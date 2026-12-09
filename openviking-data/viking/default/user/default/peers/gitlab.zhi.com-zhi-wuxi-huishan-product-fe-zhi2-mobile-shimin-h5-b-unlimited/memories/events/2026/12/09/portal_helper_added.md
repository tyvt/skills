# Summary
On 2026-12-09, usePortalNav.ts in the flood consumer app was updated with a portal-source marker and a portal-aware redirect helper mirroring the handheld business app; the helper is imported by both pages and does not create a request.ts cycle.
# 2026-12-09 (Wednesday) ChatLog:
**assistant [peer=gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited]**: I have enough context. The flood C端 needs a portal-source marker + redirect helper mirroring the handheld B端. I'll put these in `usePortalNav.ts` (already imported by both pages; no circular dep with request.ts). Let me implement.
**user [peer=gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited]**: The file D:\repository\苏住房防汛C端\src\composables\usePortalNav.ts has been updated successfully.

<!-- MEMORY_FIELDS
{
  "event_name": "portal_helper_added",
  "goal": "Add portal navigation",
  "summary": "On 2026-12-09, usePortalNav.ts in the flood consumer app was updated with a portal-source marker and a portal-aware redirect helper mirroring the handheld business app; the helper is imported by both pages and does not create a request.ts cycle.",
  "ranges": "25-26",
  "source_extraction_id": "4145135fb8b144209d6aeebdbfe3cb92",
  "version": 1,
  "memory_type": "events"
}
-->