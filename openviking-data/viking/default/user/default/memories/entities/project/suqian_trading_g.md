# Suqian Trading Platform G (宿迁交易平台G)
Suqian Trading Platform G is a pnpm workspace monorepo for code migration work and the current B-end web admin workspace for the Suqian cunliangfang (存量房) platform.

## Repository and Workspace
- Git origin for fetch and push is `http://gitlab.zhi.com/zhi/suqian/shiqu/cunliangfang/fe/zhi1-web-admin-h5-g-unlimited`; current branch is `main`.
- Local path is `D:\repository\宿迁交易平台G`, with `pnpm-workspace.yaml` present; the session working directory resolved there on 2026-12-08.
- Observed workspace members include `apps/transaction`, `packages/components`, `packages/directives`, `packages/formatters`, `packages/patterns`, `packages/permission`, `packages/request`, `packages/styles`, `packages/utils`, and `packages/views`.
- Dependencies use `workspace:*` ranges; a hidden `.dsh` directory was present, and tracked top-level non-source files included `.eslintignore`, `.eslintrc.js`, `.gitignore`, `.npmrc`, `LICENSE`, `README.md`, `gitTool.js`, `package.json`, and `pnpm-workspace.yaml`.

## Build Scripts and Output
- On 2026-12-08, root `package.json` was name `mono-pc` with `packageManager` `pnpm@7.16.0` and scripts `commit` (`node gitTool.js`), `dev`, `dev:platformb`, `build` (`pnpm --filter transaction build`), `build:platformb`, `install-dependencies` (`npm install`), `test` (`npm run --workspace=transaction build`), `lint` (`lint-staged`), and `prepare` (`husky install`); a direct read confirmed `"install-dependencies": "npm install"`, superseding an earlier note that the script did not exist.
- Root scripts use `pnpm --filter transaction build` and `pnpm --filter transaction dev`.
- No literal scripts `build test`, `build:test`, or `npm install -f` were found in the read `package.json` files; such names should come from CI or the deployment panel.
- The `apps/transaction` package is named `transaction`, version 3.0.0, described as "苏州市区存量房交易网上服务平台", with vue-cli-service scripts `dev`, `dev:platformb`, `build`, `build:platformb`, `preview`, and `report`.
- `vue.config.js` uses `outputDir "dist"`, `assetsDir "static"`, `filenameHashing false`, and dateTime file names (`js/js[name].${dateTime}.js`, `css/[name].${dateTime}.css`, compression above 10240 bytes); because `vue-cli-service build` runs inside `apps/transaction`, the real output is `apps/transaction/dist`, not the repository root.

## Deployment and Ignore Rules
- On 2026-12-08 the user required the packaged `dist` at the repository root; `tar ... dist/*` at the root, where no `dist` exists, failed with "Cannot stat: No such file or directory", and a fresh check also showed root `dist` inaccessible with exit code 2.
- On 2026-12-08, `query_env.py` reported no environment record for project 宿迁交易平台G env test, so no test environment was registered.
- No CI config file was found in the explored paths.
- `.gitignore` ignored `node_modules`, `.pnp`, `.pnp.js`, `coverage`, local env files, `.turbo`, `.vscode`, `/.idea/`, `*-lock.*`, `**/node_modules`, `dist`, `*.zip`, `*.7z`, and `*.rar`.

## Commits
- At an earlier 2026-12-08 exploration, git showed commit `93c3e53` with message `init  代码迁移` (`init code migration`) and a clean status section.
- On 2026-12-08, local git log showed `d9ba75c`: `task 3151 前端【宿找房】首页-资金监管模块：常见问题增加数据过滤，同步管理端增加展示位置字段`.
- On 2026-12-08, local git log showed `7bd1a42`: `2763 【宿找房】安全漏洞修复`.
- On 2026-12-08, local git log showed signature commits `5509e9b` (`feat(transaction): 接入请求参数 HmacSHA256 验签`) and `177f735` (`refactor(transaction): 验签改为前端硬编码密钥(对齐小程序写法)`).

<!-- MEMORY_FIELDS
{
  "category": "project",
  "name": "suqian_trading_g",
  "source_extraction_id": "24a480ecf960499a8bd6ec628c0bb7fc",
  "version": 4,
  "memory_type": "entities"
}
-->