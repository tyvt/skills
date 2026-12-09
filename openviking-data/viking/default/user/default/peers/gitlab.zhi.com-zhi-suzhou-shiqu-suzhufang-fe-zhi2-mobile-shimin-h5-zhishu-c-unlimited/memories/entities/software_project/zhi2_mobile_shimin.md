# zhi2-mobile-shimin
A uni-app project for Suzhou housing services, built only for mp-weixin.

## Build
- Builds only to mp-weixin (package.json:5-6); no H5 or App targets.
- Build command runs `uni build -p mp-weixin --outDir ../dist` plus post-processing scripts that prune main static and component wxss leaks, merge main leaks, relocate datetime-picker, uni-icons and z-paging, restore vendor deps, validate dist, and prune orphan assets.
- Package size checks passed: MAIN upload estimate 2007.2KB, pages_owner upload estimate 2037.1KB.

## Verification
- mp-weixin wxss/wxml output cannot be rendered in a browser, so agent-browser real-device screenshots are unavailable.
- Verification uses a build plus wxss/wxml artifact double-check; real-device visual acceptance (long titles, small screens, enlarged system fonts) is manual by the human.
- Build checks include zero broken component refs and `[validate-dist] ok`.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-shimin-h5-zhishu-c-unlimited",
  "category": "software_project",
  "name": "zhi2_mobile_shimin",
  "source_extraction_id": "b77df40a4c464cfeb1f9c2db79643abe",
  "version": 1,
  "memory_type": "entities"
}
-->