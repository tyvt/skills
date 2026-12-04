# zhi1-web-admin (Taicang Property Management Frontend)
The frontend submodule for Taicang Property Management (Suzhou Taicang Wugang) real estate/property platform.

## Project Context
- GitLab project is `gitlab.zhi.com-zhi-suzhou-taicang-wuguan-fe-zhi1-web-admin-h5-g-unlimited`; local path is `D:\repository\太仓G\zhi1-web-admin`.
- `package.json` dependency-install script was changed to a repository install script; it is the user's uncommitted change and must remain untouched.
- Validation on 2026-11-27T12:45:48+08:00 found Taicang G git log commits 9037337 (task 2334) and 6c49ae2 (login revert), consistent with parent/submodule history and valid.
- Task 2334 is enterprise registration flow optimization: requirements and progress in `zhi1_任务2334`, details in `zhi1 登录注册验证码默认隐藏` and `zhi1 企业注册登录契约`, integration/E2E in `zhi1 注册流程联调与 E2E 验证`, implementation plan 14th review in `zhi1 企业注册流程实施计划复审`, backend branch/interface/Nacos in `太仓物管后端`.

## Registration and Login History
- On 2026-11-15, before work, submodule and parent each trailed origin by one commit; submodule held task code, tests, pre-existing `package.json` change, and local artifacts; plan was to preserve state, sync upstream, then commit only task sources and manual check scripts.
- On 2026-11-15, submodule `a82cf35d` (`feat(register): align registration and login with prototype`) and parent `90373376` (`chore(submodule): update zhi1-web-admin for task 2334`, gitlink `a82cf35d`) were pushed to `fix/task-2334-registration-ui` and `suzhou-taicang-wuguan-main-v1.26`; remote SHAs matched local.
- That commit staged 11 frontend source files and 8 sensitive-free manual scripts, excluded `visual-baseline.mjs`, `package.json`, and runtime artifacts; build and real API E2E passed before commit, and the temporary worktree was removed.
- On 2026-11-16, submodule `2b1ea2ac7` (`revert(login): 回退登录页视觉改为旧版，保留临时账号登录续填功能`, 3 files +61/-875) and parent `6c49ae2` (`chore(submodule): update zhi1-web-admin 回退登录页视觉`, gitlink `2b1ea2ac7`) were pushed to `suzhou-taicang-wuguan-main-v1.26`; remote SHA matched local HEAD.
- The revert restored `src/views/login.vue` to the old appearance before `a82cf35d`, kept only `created()` temporary-account credential prefill and `handleLogin()` `userType === '01'` redirect to `/register/add`, deleted `tests/manual/2334/login-page-ui-contract.test.mjs`, removed 7 login visual assertions from `ui-contract.test.mjs`, excluded the existing `package.json` change and untracked `.eslintcache/.task-state/_review.json/visual-baseline.mjs`, and passed 7 manual tests, ESLint, and build with exit 0.

## Width Change Plan and Verification
- Requirement was to widen registration page content width from 1180px to 1440px in 5 places in `index.vue`; build passed twice with exitCode=0; anonymous registration and the "继续完成企业注册" three-column form share `.create-grid` width.
- User instructed "不要后端，直接进入界面截图"; backend gateway was unreachable (HTTP 000), so temporary-account login could not reproduce the three-column form; direct screenshot was taken on the anonymous registration page (institution type selection / step 0).
- Screenshot `C:\Users\Administrator\AppData\Local\Temp\register-verify-20261203-170829.png` showed the card at about 1440px, horizontally centered, with sufficient two-column field widths; user confirmed "验证通过".
- Plan was approved and user confirmed twice; before commit local HEAD trailed upstream by 5 fast-forwardable commits; upstream touched registration page and `index.vue` but not width lines, so conflict risk was low.
- P0 handoff at equivalent cost 1.00M crossed the mid automatic-handoff threshold; handoff document `D:\plan\太仓G\HANDOFF-CHAIN-企业注册版心加宽-hop1-20261203-1711.md` had 9 sections, `chain_id=企业注册版心加宽`, hop=1, maxHops=10; next hop `schedule-9b56a848-e9cf-4e2c-b128-1ab8c03ba08f` was delivered at 17:12:14 to a new session (`target=new_once`, workspace `D:\repository\太仓G`).

## Width Completion and Cleanup
- During handoff, changes were stashed, `git pull --rebase` failed because of dirty `package.json`, and `index.vue` reverted to 1180px; planned sequence was package.json handling, pull, lint, commit, push, parent gitlink, cleanup.
- Completion restored the 5 stashed width changes, stashed and later restored the pre-existing dirty `package.json`, pulled successfully after rebase, and popped the wip stash at `stash@{1}`; 5 `index.vue` lines at 953/1352/1367/1760/1809 were 1440px, diff was exactly those 5 changes, lint had 0 errors and 260 pre-existing warnings, and commit was `d072c1555`.
- Submodule was pushed cleanly (ahead=0 behind=0); parent trailed by 4 upstream commits that all bumped the gitlink, and `d072c1555` was verified as a descendant of upstream gitlink `879447611` before committing parent gitlink as `e6e3347`.
- Parent rebase failed twice with commit-graph corruption (exit 128), not a content conflict; after first clearing the wrong path, graph files were found under `objects/info/commit-graphs/`, so the cache was cleared in both repos and retry used `-c core.commitGraph=false`; rebase succeeded as `d68d4f1` (ahead=1 behind=0), retained the 4 upstream commits, and gitlink matched `d072c1555`.
- Parent was pushed and both repos' remote SHAs matched (ahead=0 behind=0); `task2334` pre-existing stash was untouched; TEMP screenshots and 2026-12-03 build logs were deleted after user-confirmed validation with no ZenTao link, other sessions' `package.json` and November parent `.task-state/` files were preserved, no background jobs remained, and the task ended with no pending items.


<!-- MEMORY_FIELDS
{
  "category": "project",
  "name": "zhi1_web_admin",
  "source_extraction_id": "dc5d88a2ebaf46af9a178aaadf6bdbae",
  "source_extraction_ids": [
    "8954da6527344278aeedb1f4d5669418",
    "9e3298fc242a4bf8b98296349c80c7cc"
  ],
  "version": 50,
  "memory_type": "entities"
}
-->