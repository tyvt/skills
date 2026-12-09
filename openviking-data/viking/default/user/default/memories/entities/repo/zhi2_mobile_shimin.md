# zhi2-mobile-shimin-h5-c-unlimited
The Wuxi citizen / Su Service Office C-end H5 parent repository contains the zhi2-mobile-admin-h5-c-unlimited submodule and used branch `main-sfb`.

## Tagging Rules
- Parent and submodule used the same annotated `YYYYMMDDHHmm` tags; Chinese comments included the submodule short hash.
- `202611041456` was an earlier paired annotated parent+submodule tag of the same form.
- Per `父模块打tag`, `202612011800` was parent-only annotated; other listed 2026-12-02 tags were parent/submodule same-name tags unless noted.

## Tag History
- `202611131548` (2026-11-13): parent `main-sfb` gitlink `a672d2e` (remote `05842ff`), submodule `dev_wuxi-sfb` `9f04cb5` (remote `30887b1`), all pushed and `git ls-remote ^{commit}` consistent; comment `苏服办跳转增加链路日志（密文脱敏）+ 缺失手机号提示改为绑定指引（子模块 9f04cb5）`.
- `202611301544` (2026-11-30): parent `c58fd72` raised gitlink to `606626e` (reverted owner-decision H5 jump to full-page jump), tag object `0cf46c74` consistent on both sides; comment `回退业主决策H5跳转为整页跳转，修复容器传参异常（子模块 606626e）`; older `202611301400` and `202611301419` kept.
- `202612011800` (2026-12-01): parent `main-sfb` `7f60d6b` (`chore(submodule): … @7a9f178`) only updated gitlink to submodule `7a9f178`; pushed with parent annotated tag.
- `202612021339` (2026-12-02): parent `4596cbf` (`表决桥接webView与灵犀持久化 @e30cc4d`) set gitlink `e30cc4d`; parent tag pushed; `origin/main-sfb=4596cbf`, `origin/dev_wuxi-sfb=e30cc4d`; no `npm run build`; deployment needed a package with `e30cc4d` before retesting owner-decision external jump.
- Other pushed 2026-12-02 tags: `202612021437` parent `f472f2a` + submodule `5708a9f` (two-second ten-tap homepage-avatar debug JSON/vote-page simulation, no build); `202612021453` fixed no-response taps with submodule `baab784`; `202612021505` used submodule `52121ca`; `202612021517` fixed return-stack pollution with vote-page `reLaunch`, submodule `8b15d89`, parent `35936f4`.

## Related Defects
- Owner-decision confirmation open failures/no responses tracked in `sfb_vote_open`; 2026-12-01 review confirmed `location.replace` reintroduced the bug and `navigation.show` should be restored.
- On 2026-12-02, direct owner-decision clicks showed face-success without face recognition and returning from another menu first returned to the decision page; a residual H5 web-view/bridge/face flag was suspected and fixed in two rounds (`202612021417`, `202612021517`).
- On 2026-12-02, ten homepage community-avatar taps at `https://wygl.wxwgzx.com:8989/szh5/sfb/` gave no response; suspected picker occlusion and unbound "Mine" avatar; root cause was fragile H5 `image` `@click` plus stale pre-`202612021437` package; fix `baab784` needed rebuild/deploy.

## Debug Trigger Implementation
- Original implementation from `5241232` + `c8c0688` added `externalWebview` avatar `avatar-gesture-layer` and `registerAvatarTap` on "Mine" to open Eruda within about 1.2s after ten taps.
- Production package `aa06655` was unrelated to pushed owner-decision commits; `5708a9f`, `baab784`, `52121ca` were not online, so testing required rebuild/deploy.
- Final `202612021505` restored `tapCounter.js`/`debugToggle.js` and the `externalWebview` gesture layer, removed the mistakenly added homepage community avatar binding, moved the vote mock from `usePortal` to `debugToggle`, simulated the vote only after ten taps opened Eruda, and reverted the earlier 3s window, `debug n/10` toast, and direct vote simulation.
- Test path: wait for `52121ca` deployment to `wygl…/szh5/sfb` (version no longer `aa06655`), open "Mine", tap the top-left round avatar ten times within about 1.2s to see `调试工具已开启` + Eruda, then simulate the vote jump.

<!-- MEMORY_FIELDS
{
  "category": "repo",
  "name": "zhi2_mobile_shimin",
  "source_extraction_id": "e46197cd391b400e8846de6fc171201d",
  "version": 17,
  "memory_type": "entities"
}
-->