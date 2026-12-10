# Cross-Repository Sprite Namespace Fix（记录）
Completed 2026-11-30 task that replaced `xmlns:link` with `xmlns:xlink` across every affected repository under `D:\repository` and pushed all changes with verified SHAs.

## Scope and Root Cause
- Original goal (verbatim): "排查所有D:\repository下面的项目，存在相同问题的都要修复" — scan all projects under D:\repository and fix every repo with the same problem.
- Same problem = generate-sprite.js writes `xmlns:link` instead of `xmlns:xlink`, leaving the xlink prefix unbound so sprite.svg symbols with xlink:href fail and icons do not display; `?v=` cache-busting was disproven and forbidden, and getBBox() is forbidden.
- Scan result: 80 projects under D:\repository → 15 contained a generator → 14 needed fixing; Yulin G was already fixed and must not be changed again.
- Chain metadata: chain_id=跨仓库sprite命名空间修复, hop=1, maxHops=10; the chain terminated at hop1 once all unfinished items cleared, with no next hop scheduled.

## Execution
- User confirmed one-shot scope: proceed with implementation, skip browser verification, commit and push only; the verification gate was skipped because 14 real-browser screenshot checks were too costly for a deterministic single-line fix already covered by static assertions and builds, with "not executed + reason" recorded.
- All 14 generate-sprite.js files were batch-replaced (xmlns:link→xmlns:xlink), passed node --check, regenerated sprites, and passed root-namespace assertions (link=0/xlink=1); each generator diff was strictly that one line.
- Strict ET.parse full-XML validation failed in 6 repos because of pre-existing malformed source SVGs (`<style type="text/css"></defs>` mismatched tags) that browsers tolerate; acceptance therefore used root-node namespace checks, not full-document parse.
- 14/14 builds passed (vite build + verify:map-key); Yixing's missing `cross-env` was handled with a direct vite rebuild, and Yuanqu's second generator was rebuilt after its fix.
- Credentials used wincred (the global manager was broken) via GIT_CONFIG_COUNT env injection; commit identity user.name=ty / user.email=example@example.com was injected via git env config after GIT_CONFIG_GLOBAL=/dev/null had stripped it.

## Commit Scope and Discrepancies
- 14 parent repos were committed and pushed (only generate-sprite.js staged; 4 behind repos rebased first: 惠山二期G +13, 江阴 +1, 省协会G +1, 苏州监测V3 +4); all SHAs verified pushed and all 14 worktrees clean.
- 3 submodules (园区物管2.0, 宜兴公共收益, 淮安物管) tracked sprite.svg; those sprites plus parent gitlinks were committed and pushed, while pre-existing dirty files (package.json, version.json, report.html) were never staged.
- 园区物管2.0 had a second generator scripts/generate-sprite.cjs tracked in the zhi2-web-admin submodule and actually called by its vite build; it also carried xmlns:link and was fixed, committed in the submodule, with its parent gitlink pushed.
- Handoff-document discrepancies, with actual code prevailing: the doc claimed git ls-files '*sprite.svg' was 0 everywhere but 3 submodules track sprite.svg; it claimed 产品2.0/dist/.../sprite.svg was the only tracked sprite but that file is untracked; it found only generate-sprite.js and missed 园区's cjs generator.
- The original Yulin G sprite cache chain that located the xmlns:link root cause is in sprite_cache_handoff; this cross-repo task expanded that single fix to every affected repository.

<!-- MEMORY_FIELDS
{
  "category": "tech_doc",
  "name": "crossrepo_sprite_fix",
  "source_extraction_id": "9950bec712124c289815f99d340debc3",
  "version": 1,
  "memory_type": "entities"
}
-->