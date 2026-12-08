# zhi1-mobile-shimin-h5-zhishu-c
Kunshan Wugang C-end is a uni-app and Vue 3 H5 project whose GitLab path is `gitlab.zhi.com/zhi/suzhou/kunshan/wuguan/fe/zhi1-mobile-shimin-h5-zhishu-c-unlimited`, with `main` as its main branch.

## Project Configuration and Audit
- The package manager is npm; H5 builds use `npm run build` and mini-program builds use `npm run build:mp`.
- The personal center page is `src/pages_home/personal.vue`; the vConsole utility is in `src/utils/vconsole.js`, and `vconsole` is already a project dependency.
- Locally, the project is deployed through a standalone nginx site on port 8190.
- A 2026-11-29T10:12:22+08:00 audit was valid: Kunshan citizen `.git/config` remote matched `gitlab.zhi.com/.../zhi1-mobile-shimin-h5-zhishu-c-unlimited`, and vConsole, `pages_home/personal`, and `build:mp` hits confirmed the project details.

## Known Issues and Residuals
- `npm run build:mp` fails because of a pre-existing axios adapter resolution issue (`axios/lib/core/createError`, from `node_modules/axios-miniprogram-adapter`), unrelated to the change.
- Existing `.npmrc`/`vite.config.js` changes and untracked files in the worktree predated the session and were not included in the feature commit.

## Key Commit
- On 2026-11-27, commit `4600470` "feat: personal center avatar taps 10 times to open vConsole console" was pushed to `origin/main`.

<!-- MEMORY_FIELDS
{
  "category": "project",
  "name": "zhi1_mobile_shimin",
  "source_extraction_id": "b1cf2e9c22244fffa24714be5957cac9",
  "version": 6,
  "memory_type": "entities"
}
-->