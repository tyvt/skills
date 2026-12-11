# zhi1 任务2334 提交推送与登录回退
太仓G zhi1-web-admin 在任务 2334 中的 2026-11-15/16 提交推送、登录视觉回退与测试收尾记录。

## 历史核对与推送
- 2026-11-27T12:45:48+08:00 验证太仓G git log 的 `9037337`（任务 2334）与 `6c49ae2`（登录回退）和父子模块历史一致、有效。
- 2026-11-15 工作前：子模块与父仓库各落后 origin 1 个提交；子模块含任务代码、测试、`package.json` 既存改动与本地产物；计划保留状态、同步上游、只确认任务源文件和手写检查脚本。
- 2026-11-15 推送：子模块 `a82cf35d`（feat(register): align registration and login with prototype）与父仓库 `90373376`（chore(submodule): update zhi1-web-admin for task 2334，gitlink `a82cf35d`）到 `fix/task-2334-registration-ui` 与 `suzhou-taicang-wuguan-main-v1.26`；远端 SHA 与本地一致；提交含 11 个前端文件和 8 个手写脚本、无敏感数据，排除 `visual-baseline.mjs`、`package.json` 与运行时产物；提交前 build 与真实 API 的 E2E 通过，临时 worktree 已移除。

## 登录回退
- 2026-11-16 推送：子模块 `2b1ea2ac7`（revert(login): 回退登录页视觉改为旧版，保留临时账号登录续填功能，3 文件，+61/-875）与父仓库 `6c49ae2`（chore(submodule): update zhi1-web-admin 回退登录页视觉，gitlink `2b1ea2ac7`）到 `suzhou-taicang-wuguan-main-v1.26`；远端 SHA 与本地 HEAD 一致。
- 回退把 `src/views/login.vue` 恢复至 `a82cf35d` 之前，仅保留 `created()` 中临时凭据预填与 `handleLogin()` 在 `userType === '01'` 时跳转 `/register/add`。
- 回退删除 `tests/manual/2334/login-page-ui-contract.test.mjs`，从 `ui-contract.test.mjs` 移除 7 条登录视觉断言；保留 `package.json` 既存改动及未跟踪文件 `.eslintcache`、`.task-state`、`_review.json`、`visual-baseline.mjs`；7 个手写测试、ESLint、build 均 exit 0。

<!-- MEMORY_FIELDS
{
  "category": "任务",
  "name": "zhi1_task2334_push",
  "source_extraction_ids": [
    "8b6e010b742341afbd2e7e365864bfc7",
    "90dab15087d2489ababfb0a53b711dad"
  ],
  "version": 1,
  "memory_type": "entities"
}
-->