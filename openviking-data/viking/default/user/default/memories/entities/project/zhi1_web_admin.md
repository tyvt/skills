---
audit_status: valid
last_checked: 2026-11-28T20:24:02+08:00
verdict_note: zhi1-web-admin 命中太仓G/package-lock.json 与 zhi1-web-admin/_review.json，项目归属与路径属实
---
# zhi1-web-admin (Taicang Property Management Frontend)
The frontend submodule for Taicang Property Management (Suzhou Taicang Wugang) real estate/property platform.

## Project Context
- GitLab project is `gitlab.zhi.com-zhi-suzhou-taicang-wuguan-fe-zhi1-web-admin-h5-g-unlimited`; local path is `D:\repository\太仓G\zhi1-web-admin`.
- `package.json` dependency-install script was changed to a repository install script; it is the user's uncommitted change and must remain untouched.
- Validation on 2026-11-27T12:45:48+08:00 found Taicang G git log commits 9037337 (task 2334) and 6c49ae2 (login revert), consistent with parent/submodule history and considered valid.

## Registration Commits
- On 2026-11-15, before work, submodule and parent each trailed origin by one commit; submodule contained task code, tests, pre-existing `package.json` change, and local generated artifacts; plan was to preserve state, sync upstream, then commit only task sources and manual check scripts.
- On 2026-11-15, submodule `a82cf35d` (`feat(register): align registration and login with prototype`) and parent `90373376` (`chore(submodule): update zhi1-web-admin for task 2334`, gitlink `a82cf35d`) were pushed to `fix/task-2334-registration-ui` and `suzhou-taicang-wuguan-main-v1.26`; remote SHAs matched local.
- That commit staged 11 frontend source files and 8 sensitive-free manual scripts, excluded `visual-baseline.mjs`, `package.json`, and runtime artifacts; build and real API E2E passed before commit, and the temporary worktree was removed.

## Login Revert
- On 2026-11-16, submodule `2b1ea2ac7` (`revert(login): 回退登录页视觉改为旧版，保留临时账号登录续填功能`, 3 files +61/-875) and parent `6c49ae2` (`chore(submodule): update zhi1-web-admin 回退登录页视觉`, gitlink `2b1ea2ac7`) were pushed to `suzhou-taicang-wuguan-main-v1.26`; remote SHA matched local HEAD.
- Revert restored `src/views/login.vue` to the old appearance before `a82cf35d`, keeping only `created()` temporary-account credential prefill and `handleLogin()` `userType === '01'` redirect to `/register/add`.
- Revert deleted `tests/manual/2334/login-page-ui-contract.test.mjs` and removed 7 login visual assertions from `ui-contract.test.mjs`; it excluded the existing `package.json` change and untracked `.eslintcache/.task-state/_review.json/visual-baseline.mjs`; 7 manual tests passed, ESLint and build exited 0.

## Related Memories
- Task 2334 is enterprise registration flow optimization: requirements and round progress in `zhi1_任务2334`, details in `zhi1 登录注册验证码默认隐藏` and `zhi1 企业注册登录契约`, integration/E2E in `zhi1 注册流程联调与 E2E 验证`, implementation plan 14th review in `zhi1 企业注册流程实施计划复审`, and backend branch/interface/Nacos configuration in `太仓物管后端`.

<!-- MEMORY_FIELDS
{
  "category": "project",
  "name": "zhi1_web_admin",
  "source_extraction_id": "9380b95ef903495186f14e1f1f46e680",
  "source_extraction_ids": [
    "8954da6527344278aeedb1f4d5669418",
    "9e3298fc242a4bf8b98296349c80c7cc"
  ],
  "version": 47,
  "memory_type": "entities"
}
-->