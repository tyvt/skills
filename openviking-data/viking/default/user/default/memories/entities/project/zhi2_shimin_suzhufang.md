# zhi2-mobile-shimin-h5-b-unlimited

uni-app Vue3 H5 submodule repository on branch `main-suzhufang`, serving the Suzhufang (苏住房) H5 jump domain; GitLab project path `zhi-wuxi-huishan-product-fe/zhi2-mobile-shimin-h5-b-unlimited`.

## Configuration
- `src/env/mp.js:6` defines `H5_BASE`; `src/pages/workbench/index.vue:221` composes it as `${H5_BASE}/#${route}`, so the stored value must have no trailing slash.
- Current `H5_BASE` (confirmed 2026-11-30): `http://unlimited.c.h5.query.mobile.v2.suzhufang.shiqu.suzhou.test.zhishusz.com` without a trailing slash.
- The previous stored value used the `...test.zhi.com` domain; the 2026-11-30 change replaced it.

## Git Workflow
- A plan/todo and a baseline `npm run build` (exit 0) are required before landing changes; post-change build also exit 0.
- Global Git credential helper `manager` is not resolvable in this shell; use `wincred` with `git-credential-wincred.exe` explicitly.
- Commit `0bc7609` (H5_BASE change) was rebased onto newer `origin/main-suzhufang` (remote had 5 new commits) and pushed as `5ad195d..0bc7609`.
- Pre-existing untracked `bun.lock` was left out of the commit.

<!-- MEMORY_FIELDS
{
  "category": "project",
  "name": "zhi2_shimin_suzhufang",
  "source_extraction_id": "ebbff149c46b405eb0e6e7050670ca4e",
  "version": 1,
  "memory_type": "entities"
}
-->