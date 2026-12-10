# zhi2-mobile-h5（实体记录）
zhi2-mobile-h5 is the H5 frontend app for the 园区V2H5 (Suzhou Yuanqu benefit) system, checked out at `D:\repository\园区V2H5`.

## Announcement Routing
- `getAnnouncementJumpUrl(msg)` in `announcement.js` returns `/pages_sinking_fund/` deep links unchanged.
- It defines `PUBLICITY_DETAIL_PAGE = '/pages_owner/publicNotice/publicityDetail'` and `PUBLICITY_SOURCE_TYPES = ['candidate_confirm', 'committee_version', 'benefit_apply']`.
- If `msgUrl` contains `/pages_owner/elect/` (with an `id`) or `sourceType` is `decision` with `sourceId`, it routes to `ELECT_RESULT_PAGE?id={electId}`.
- If `sourceType` is in `PUBLICITY_SOURCE_TYPES` and `sourceId` exists, it routes to `/pages_owner/publicNotice/publicityDetail?publicityId={sourceId}&sourceType={sourceType}`; otherwise it falls back to `/pages_common/announcement/detail?msgId={msgId}`.
- `pages.json` announcement routes include `announcement/detail`, `announcement/index`, `committee/application/announcement`, `community/announcement/index`, `project/announcement/index`, and `subdistrict/announcement/index`.

## Local Development
- The local dev server runs at `http://localhost:8201` using hash routes such as `/#/pages_common/announcement/index`.
- The browser session `zt-login` was used for announcement deep-link verification on 2026-12-08.

<!-- MEMORY_FIELDS
{
  "category": "frontend",
  "name": "zhi2_mobile_h5",
  "source_extraction_id": "f0a4f2cd7abc4d319c677c8751b9e103",
  "version": 1,
  "memory_type": "entities"
}
-->