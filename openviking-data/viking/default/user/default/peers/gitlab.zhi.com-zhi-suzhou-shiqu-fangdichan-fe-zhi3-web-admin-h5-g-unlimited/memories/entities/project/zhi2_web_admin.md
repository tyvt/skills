# zhi2-web-admin
A Vue-based frontend admin subproject for Suzhou property management, part of Suzhou Real Estate Monitoring V3, with backend entity szfc_v3_backend.

## Version history
- Latest recorded submodule HEAD is ef9ce113c (bug7125 fix, pushed 2026-12-01, parent gitlink 26d83a1); previous HEAD is 9a324be7f (bug6476 fix, pushed 2026-11-24).
- Older commits include b8cd24a67 containing bug6190 fix f3c67f86b, 99cf5f75f for bug6147, cfe2fb985 for bug6179, 8510f1e96 for bug6160, ec1a252c5 for bug6155, 6d60eb581 for bug6143, a7cb8056c for bug6112, 1141777b6 for bug6138, 46d1d0cb5 for bug6128/6129, and de6ee70bb for bug6180.
- Builds use npm run build (vite-build.mjs); submodule node_modules has vite 8.3.5 while root node_modules has vite 5.4.11, and bun install can avoid version conflicts during worktree rebuilds.
- Worktree builds set vite rootDir=../ to the main repository, outDir to the main root dist served by nginx 8098, and env to the main root env; dist is shared, and concurrent builds once left stale version.json before a later build converged it.
- After rebuild, dist/version.json gitHash must equal the submodule HEAD; on 2026-11-24, 9a324be7f matched.

## Worktree and bugfix notes
- Do not junction a worktree to the main workspace node_modules: git worktree remove --force can delete main dependencies (bug6129 incident E-032, five items left, npm install restored 125 packages); remove links with cmd /c rmdir.
- The safe pattern is a junction to the submodule's own node_modules (bug6155 and bug6147); if a worktree is a sibling of the submodule, Node cannot resolve parent-hoisted packages such as @wangeditor, so copy changes to the main submodule for build verification.
- Removed worktrees include szfc-v3-wt-prefund-new (merged develop/v3.0.0 588f0c434; branch feature/prefund-account-agreement-1413-1415 kept), zhi2-web-admin-wt-navbar-home, wt-bug6084 (eab41abd7→58f225ac6), wt-bug6190 (b8cd24a67), and bug#6092/6093/6099/6116/6138/6147/6159/6163/6179 worktrees.
- Bug#6012 used two worktrees (fix/bug6012-detail-gap and fix/bug6012-revert-3col) and merged develop/v3.0.0 e4515310b; old branch fix/bug6012-parcel-dialog-3col was kept; bug#6076/6057/6079 worktrees were removed after merge.
- Parallel tasks left untouched were wt-bug6085, wt-bug6105, and deploy/nginx.conf during the 2026-11-24 bug6476 task; detailed change points, commits, and ZenTao statuses are in the zhi2_web_admin_bugfix entity, and bug7312 frontend changes in src/views/supervision/unblock/plan/components/AppropriateTable.vue:243-249 with baseline/post-change builds and single-file eslint all passing on 2026-12-09 remain pending commit closure.


<!-- MEMORY_FIELDS
{
  "category": "project",
  "name": "zhi2_web_admin",
  "source_extraction_id": "e1f17110175340588f294cb12badf2ff",
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "source_extraction_ids": [
    "16c965ff80f34791a3ac678de02939c9",
    "7910f4f9dc52422dbe653635d19ce652"
  ],
  "version": 42,
  "memory_type": "entities"
}
-->