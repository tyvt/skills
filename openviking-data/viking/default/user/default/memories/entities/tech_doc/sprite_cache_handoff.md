# Menu Icon Sprite Cache Fix Handoff
Completed handoff chain for fixing missing menu-management icon dropdown icons on the Yulin G environment by correcting the sprite SVG namespace; closed at hop7 on 2026-11-30.

## Goal and Constraints
- Goal: fix "many icons not showing" in the UAT menu-management icon dropdown (text only, no graphics); chosen fix adds a version/hash parameter to the sprite URL.
- Acceptance: dropdown icons all render, build passes, user confirms the verification image, and changes are committed and pushed.
- P0 correction: getBBox() is disproven (always 0 for cross-document `<use>`); only screenshot visual plus performance.getEntriesByType('resource') are reliable; do not rerun getBBox experiments.
- Chain conflict: document section 5 says maxHops=10, but AGENTS.md (2026-11-23 P0) says no maxHops/no last-hop label and termination only when unfinished items clear; following document priority, continue by chain metadata.
- P0 gate and handoff: code changes require rewriting the plan → plan_review → human confirmation; the 1.00M handoff threshold was crossed at a clean boundary, so hop5 made no code edit, build rerun, or commit.

## Completed and Disproven
- hop1: plan review, vite.config.js/SvgIcon change, build passed, and 8122 homepage 20/20 icons normal.
- hop2: getBBox disproven, icon names match all 413 symbols, and external sprite loads normally.
- hop3: `?v=f1ffb1fa` landed on 8122 (homepage 20/20 `<use>`, sprite.svg 720 KB/413 symbols, no CORS/load errors); the injected IconSelect replica test was unreliable (only `12345工单查询` of 12 rendered, likely an innerHTML Chinese-fragment artifact).
- hop4: the user provided a new account and reported the problem persists after a dev-server restart; hop4 logged out to switch accounts but a dialog was covering and the handoff threshold was hit.
- hop5 cache-busting disproven: in the real 8081 Vue IconSelect dropdown all 414 `<use>` hrefs carry `?v=f1ffb1fa` yet only ~7 of 24 visible entries render; A/B with/without `?v=` is identical (~410 blank), so caching is not the cause.

## Root Cause and Verification
- Root cause: `public/assets/images/sprite.svg:1` root uses `xmlns:link` but symbols 8+ use `xlink:href`, leaving the `xlink` prefix unbound so `ET.parse()` reports `unbound prefix: line 8`; the first 7 pure-vector symbols render while 8–413 fail to parse and are blank.
- Blank symbols embed a raster PNG via `<pattern><image data:...>` while working symbols are pure vector `<g><path>`; names starting with `icon-` yield `#icon-icon-…` blanks, but symbol completeness is 413/413 so names are not the issue.
- Diagnostic confirmation: patching the namespace to `xmlns:xlink` made the previously blank "一般表决" and "icon-nsh" render normally.
- hop5 session 2026-11-30 03:12–03:21 on 8081 reproduced the problem in the real menu-management popup; diagnostic DOM injections and temp scripts were cleaned up with no background tasks left.
- hop5 wrote the 9-section handoff D:/plan/榆林G/HANDOFF-CHAIN-榆林G菜单图标sprite缓存破坏-hop5-20261130-1119.md (§4 lists unfinished items).

## Blocker and Next Hop
- hop3 blocker: the 8122 account had no menu-management route (#/system/menu redirects home), so the popup could not be reproduced and the user was asked per §9 item 4.
- hop3 session: 2026-11-30 02:34–03:12 on 8122 with account {{ov_privacy:default:viking://~/privacy/credential/deploy_env-yulin-g-test-property#/values/username}} and session spritefix-7691d66f1c34.
- hop4 wrote a 9-section handoff document (§4 lists unfinished items) and scheduled hop5; hop5 located the root cause and achieved its goal, but the fix still required a new plan and human confirmation.
- hop6 scheduled 2026-11-30 11:21 +08 as a new session: patch namespace + bump version → re-review → 8081 real-popup verification → commit and push.
- Closure: the chain completed on 2026-11-30 at hop7 (namespace fix applied, verification confirmed by the user, commits caeb3da96 and 34de20b pushed); current state is tracked in the Yulin G menu sprite issue card.

<!-- MEMORY_FIELDS
{
  "category": "tech_doc",
  "name": "sprite_cache_handoff",
  "source_extraction_id": "9950bec712124c289815f99d340debc3",
  "version": 4,
  "memory_type": "entities"
}
-->