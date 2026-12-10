# 记录 Community Switch Card（记录）

---
audit_status: valid
last_checked: 2026-11-27T08:14:11+08:00
verdict_note: 小程序 home.vue 有 community-card/showCommunitySwitch，portal-user.js 有 syncPortalHouseSelection/houseList，属实。
---
# Community Switch Card
home.vue adds community-card between carousel and menu; shows switch entry when houseList.length > 1, calls syncPortalHouseSelection to update houseId/project and write snapshot.
## Behavior
- community-card inserted between swiper and menu grid in home.vue
- Visible only when portalUser.houseList.length > 1
- Selection calls syncPortalHouseSelection to update houseId/project and persist snapshot
## Constraints
- Menu grid and bottom tab bar remain unchanged
- Community name sourced from getActiveHouseFromPortalUser
## Attribution
- Source session: afb09671-9f86-4f6b-bab5-1a2b4c3931ef; code baseline: none
- Files: home.vue, externalWebview.vue, portal-user.js

## 验证与归属
- 所属项目：小程序
- 验证证据：extracted source=cursor project=小程序
- 来源会话：afb09671-9f86-4f6b-bab5-1a2b4c3931ef

<!-- MEMORY_FIELDS
{
  "category": "mini_program_tech",
  "name": "community_switch_card",
  "source_extraction_id": "2682297093f14d8fbda8251389becd32",
  "version": 1,
  "memory_type": "entities"
}
-->