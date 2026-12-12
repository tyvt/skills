---
decision_id: -/zhi2-web-admin-9cb987bd-config
source_repo: 门户/zhi2-web-admin
commit_sha: 9cb987bd067c9fea7c832de52ebed8bfeb1b6f37
created: 2026-10-21
dedup_key: config:3d3c07915f2cb981
memory_type: config
---

# feat(portal): enhance portal functionality with new components and loading experience



- Introduced `PortalDetailHeader` and `PortalDetailFooter` components for consistent dialog headers and footers across the portal.
- Added `PortalSkeleton` component to provide a loading skeleton for secondary pages, improving user experience during data fetching.
- Updated `PortalDialogHost` to manage loading states and integrate the new skeleton component.
- Enhanced `UnifiedLogin` and `AnnouncementDialog` to utilize the new header component for a unified appearance.
- Adjusted styles and layout for various components to ensure consistency and improved usability.
- Updated routing logic to determine when to display the skeleton screen based on the current route.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->