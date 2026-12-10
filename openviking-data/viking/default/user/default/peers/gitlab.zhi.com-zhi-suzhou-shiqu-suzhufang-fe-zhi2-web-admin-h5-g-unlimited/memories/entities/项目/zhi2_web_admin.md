# zhi2-web-admin (Suzhufang G)（记录）
The Suzhufang G back-office front end is a Git-based project; repository root is D:\repository\苏住房G on Windows.

## Repository and environment
- Local site port is 8101; vite.config.js main-checkout builds to the repo-root dist served by local nginx; a 2026-11-14 check confirmed the candidate-site HTTP response matched the worktree build.
- Navbar component is src/layout/components/Navbar.vue; visual regression case is e2e/home-v2/navbar-visual.spec.mjs; full-image acceptance threshold is 99.5%; real meta.icon takes priority over title fallback for visual candidates.
- Submodule main checkout is on develop/v2.6.2-suzhufang, not detached; 2026-11-24 baseline: parent dirty=5, submodule dirty=7 unrelated files not to be touched, screen-motion worktree not moved, behind=1.
- Login endpoint is /security/auth/userLogin with username/password/code/uuid; admin account is {{ov_privacy:default:viking://~/privacy/credential/deploy_env-huishan-g-dev#/values/username}}; password is encrypted on the front end.
- Arithmetic captcha examples: 6*9=54 and 7-7=0 after refresh on 2026-11-24, 4*1=4 at 2026-12-07 02:52; use agent-browser to read the image, fill account/password, then JS-click, or press Enter if the button is covered; base64,undefined in the captcha src was fixed by refreshing the page; expired captchas need an image refresh before retry.
- 2026-12-07 reliable captcha decoding: saved the base64 data URL to a file, decoded to /tmp/captcha.jpg or C:\Users\Administrator\AppData\Local\Temp\captcha.jpg, and used read_image plus vision; two analyses agreed; eval commands use outer single quotes and inner double quotes because the shell strips nested single quotes; arrow functions cause SyntaxError, so simple expressions are required.
- Sidebar menu clicks are often obscured by .menu-title--text and --force does not work; navigate directly to the target hash route.
- 2026-12-07 env config: suzhufang-g local=8165, dev=8166, test=8167 on http://localhost; "gusu test" resolves to suzhufang-g/test (8167), once refused connections but accessible 2026-12-07 02:52-02:55 when login and refund page loaded.
- 2026-12-08 workable local frontend entry: http://localhost:8167/#/login?redirect=%2Findex, title "ST维修资金-苏住房智慧物业ST", tabs 用户登录/机构登录, username/password/captcha fields; the bare agent-browser alias intermittently failed with EXIT=126, while its full-path .cmd wrapper works and launches agent-browser-win32-x64.exe.

## Build and commit rules
- Commits must be made in an isolated worktree; baseline builds and later verification run in the original repo root with the same installed dependencies; isolated worktree dependency layout may not find project Vite, so a 1-second baseline build is not a source error.
- Vite treats the parent repo directory as env and dist root; isolated worktrees must preserve the full parent structure; a build log silent for 120 seconds may still be running and can complete, so do not rerun.
- ESLint must run in the submodule working directory with relative paths; absolute paths fail @/ alias resolution.
- Candidate and formal builds use an absolute staging outDir; staging must pass full E2E and version checks before replacing formal dist; failures or test markers require restoring the backup; test-mode builds run through a background watchdog with a temp state log; E2E uses a one-time watchdog wrapper with UI-helper config disabled/restored in finally while checking empty permissions, bidirectional scrolling, active-item visibility, and test-marker scanning.

## Task and defect pointers
- Task 2468 navbar redesign is in task2468_navbar_visual; ZenTao 2788 add-button permission character is in zentao_2788; histories for bugs 6899, 6941, 5239, 6953, 7099, 7097, 7300 and ZenTao 2730 are stored as separate event memories.

<!-- MEMORY_FIELDS
{
  "category": "项目",
  "name": "zhi2_web_admin",
  "source_extraction_id": "e755fa36727947bb983b6ae1d7413fb4",
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited",
  "source_extraction_ids": [
    "5d0db96366bc468f84e203438485ba92",
    "707754838db84be486464e18fa56198a"
  ],
  "version": 28,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "category": "项目",
  "name": "zhi2_web_admin",
  "source_extraction_id": "e755fa36727947bb983b6ae1d7413fb4",
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited",
  "source_extraction_ids": [
    "5d0db96366bc468f84e203438485ba92",
    "707754838db84be486464e18fa56198a"
  ],
  "version": 28,
  "memory_type": "entities"
}
-->