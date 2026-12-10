# zhi2-mobile-shimin（实体记录）
Su Housing owners' H5/uni-app Vue3 app for initiatives and signatures at D:\repository\苏住房C\zhi2-mobile-shimin, with backend transaction/push services on gitlab.zhi.com.

## Identity And Origin
- Submodules main-v2.1/mp/sfb had gitlinks 2a8d1eb7 (parent f5212d5), e3635bf3 (parent 4ddde2c), and b5ab9af6 (parent b43c13b); parent repo is 苏住房C with GitLab path zhi2-mobile-shimin-h5-zhishu-c-unlimited and gitlinks suzhou-shiqu-suzhufang-main-v2.1, suzhou-shiqu-suzhufang-main-v2.1-mp, and dev-sfb.
- It covered second-hand houses, new houses, loan guides, and policy pages; there was no baseline; origins included Cursor session fd000b83-ec69-43c3-8313-394ae8ba40c3; verification was in 苏住房C with evidence `extracted source=cursor project=苏住房C`.
- On 2026-11-09, flood-control C-end suzhufang-fe/zhi2-mobile-query-h5 referenced it for home/Mine pages; the 2026-11-28T20:22:22+08:00 valid audit confirmed menuRouteMap/propose-new points to Su Housing C/szffluzm and zhi2-mobile-shimin and the structure/migration description.

## Migration And Environment
- Added propose-new for Yulin owner initiatives: list, create, proposal-item-detail, detail, detailResponse, SignBoard, CancelPopup, DecisionList, and utils.js.
- A report described four signature steps: addAppSuggest with top-level `signatureUrl`, cancelSuggestV2 with revocation `signatureUrl`, and appSuggestResponse with `suggestResponseStatus` 1/2 plus `signatureUrl`.
- Old propose pages were replaced; menuRouteMap.js/pages.json point to propose-new; the work-order module migrated from the Yulin miniprogram; property.js moved to `/property/workOrder/app/` APIs covering index, add, submit, five pages, and RepairCard.
- `build:mp-weixin` failed from a pre-existing ZsPaging.vue error reproduced on clean HEAD; pre-commit lint-staged failed from a missing parent-workspace module; commits used `--no-verify`.
- Gitee was an obsolete personal fork; correct destination was origin at gitlab.zhi.com. Deployment used nginx UI/admin port 9000, site 家园区一网通办H5.conf, D:\nginx, listen 8093, base `/wechatapph5/`, root project dist; main branch dev-v; bun and eslint installed at parent root required running there.

## Build And Scripts
- The project builds only to mp-weixin (package.json:5-6), with no H5 or App targets; build output was written to parent repo `../dist` (苏住房C/dist), while nginx served zhi2-mobile-shimin/dist, so sync was required before local browser verification.
- package.json named `uni-preset-vue` version `0.0.0`; `dev` ran `uni -p mp-weixin --outDir ./dist`; `build` ran `uni build -p mp-weixin --outDir ../dist` then prune-main-static.mjs, merge-main-leaks.mjs, relocate-datetime-picker.mjs, relocate-z-paging.mjs, relocate-uni-icons.mjs, restore-main-vendor-deps.mjs, prune-component-wxss-leak.mjs, validate-dist.mjs, and prune-orphan-assets.mjs.
- Other scripts: `compress:images` (`node scripts/compress-images.mjs`), `size:main` (`node scripts/size-main-package.mjs`), `size:owner` (`node scripts/size-owner-package.mjs`), `lint:fix` (`eslint --ext .js,.vue src/ --fix`), `type-check` (`vue-tsc --noEmit`), and `prepare` (`husky install`); lint-staged ran `npx eslint --fix` on `src/**/*.{js,vue}`.
- Runtime dependencies: @dcloudio/uni-app, @dcloudio/uni-components, @dcloudio/uni-h5, and @dcloudio/uni-mp-weixin 3.0.0-3080720230703001; @dcloudio/uni-ui 1.4.28; dayjs 1.11.9; echarts 5.4.1; md5 2.3.0; pinia 2.0.32; vue 3.2.45; and z-paging ^2.8.8.
- QuestionDetail is in pages_my at `#/pages_my/onlineService/QuestionDetail`; news detail also exists as `pages/news/detail`.

## Verification And References
- mp-weixin wxss/wxml output cannot be rendered in a browser, so agent-browser real-device screenshots are unavailable.
- Verification uses a build plus a wxss/wxml artifact double-check; real-device visual acceptance for long titles, small screens, and enlarged system fonts is manual by the human.
- Build checks include zero broken component references and validate-dist checks.
- Package size checks passed: MAIN upload estimate 2007.2KB and pages_owner upload estimate 2037.1KB.
- Visit-log details, technical patterns, UI precedents, and incidents are in `registros_zhi2_mobile`; planning conventions, front-end validation, and the 苏住房C write gate are in `plano_suzhufang_c`.

<!-- MEMORY_FIELDS
{
  "category": "project",
  "name": "zhi2_mobile_shimin",
  "source_extraction_id": "eb40d64555464553b511e1aa0731ae5f",
  "version": 34,
  "memory_type": "entities"
}
-->