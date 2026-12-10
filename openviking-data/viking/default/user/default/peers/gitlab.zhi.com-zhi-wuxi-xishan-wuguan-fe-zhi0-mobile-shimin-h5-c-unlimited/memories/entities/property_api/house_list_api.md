# House List API（记录）
In the Wuxi Xishan Owner Decision H5 (无锡锡山业主决策H5) project, `/version/1/app/listHouse` is the house list API, while `/property/complex/listComplexCommunitySubdistrictByToken` returns switchable communities.

## House List Endpoint
- `/version/1/app/listHouse` is the actual house list endpoint, wrapped by `listHouse` in `src/apiV1/auth.js`; it returns `res.rows`, is paginated through `useLoadMore`, and is rendered by `houseCard`
- Two paths feed the same `list` in `src/pages/index/house.vue`: out-login/production (`VITE_APP_OUT_LOGIN === 'true'`) uses `listHouse`; non-out-login/dev uses `getMyHouseList` (`/property/ctUserIdentity/listByTokenAndIdentityTypeAndIdentityStatus`)
- `getList()` maps each `res.rows` item into a card item with `projectName` and a composed `houseCode` from building/unit/room fields

## Community Subdistrict Endpoint
- `/property/complex/listComplexCommunitySubdistrictByToken` returns the current user's switchable community/subdistrict/street list for the `projectNameList` dropdown; it does not return houses
- It is wrapped twice in `src/api/property.ts`: `listComplexCommunitySubdistrictByToken` (line 3) and `userCanChange` (line 249), both calling the same URL

## Verification
- Findings came from reading `src/pages/index/house.vue`, `src/apiV1/auth.js`, and `src/api/property.ts` on 2026-12-07

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited",
  "category": "property_api",
  "name": "house_list_api",
  "source_extraction_id": "9453d075ebe74af7a45383de60c95526",
  "version": 1,
  "memory_type": "entities"
}
-->