# Summary
The user decided that the test environment must not call the `/version/1/app/listHouse` house list API. The user then inspected environment checks (`import.meta.env.MODE == 'test'` and `VITE_APP_OUT_LOGIN`) in `src/apiV1/index.js`, which relate to the `listHouse` path used in `src/pages/index/house.vue`.
# 2026-12-07 (Monday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: 测试环境不要调用/version/1/app/listHouse
...
**user [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: ...js:46 |     const isOutLogin = import.meta.env.VITE_APP_OUT_LOGIN === 'true'
D:\repository\无锡锡山业主决策H5\src\apiV1\index.js:82 |         if (import.meta.env.MODE == 'test') {
D:\repository\无锡锡山业主决策H5\src\http\http.ts:66 |             const isOutLogin = import.meta.env.VITE_APP_OUT_LOGIN === 'true';
D:\repository\无锡锡山业主决策H5\src\http\http.ts:224 |           const isOutLogin = import....

<!-- MEMORY_FIELDS
{
  "event_name": "skip_list_house",
  "goal": "Skip listHouse in test env",
  "summary": "The user decided that the test environment must not call the `/version/1/app/listHouse` house list API. The user then inspected environment checks (`import.meta.env.MODE == 'test'` and `VITE_APP_OUT_LOGIN`) in `src/apiV1/index.js`, which relate to the `listHouse` path used in `src/pages/index/house.vue`.",
  "ranges": "149,175-177",
  "source_extraction_id": "9453d075ebe74af7a45383de60c95526",
  "version": 1,
  "memory_type": "events"
}
-->