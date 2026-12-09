# Suqian Trading Platform G (宿迁交易平台G)
Suqian Trading Platform G is a pnpm workspace monorepo and the current B-end web admin workspace for the Suqian cunliangfang (存量房) platform.

## Repository and Workspace
- Git origin for both fetch and push is `http://gitlab.zhi.com/zhi/suqian/shiqu/cunliangfang/fe/zhi1-web-admin-h5-g-unlimited`; current branch is `main`.
- Local path is `D:\repository\宿迁交易平台G`, `pnpm-workspace.yaml` is present confirming a pnpm workspace layout, and the current session working directory also resolves to that path.
- Observed workspace members include `apps/transaction`, `packages/components`, `packages/directives`, `packages/formatters`, `packages/patterns`, `packages/permission`, `packages/request`, `packages/styles`, `packages/utils`, and `packages/views`.

## Build Scripts and Output
- On 2026-12-08, root `package.json` was read as name `mono-pc` with `packageManager` `pnpm@7.16.0` and scripts `commit` (`node gitTool.js`), `dev`, `dev:platformb`, `build` (`pnpm --filter transaction build`), `build:platformb`, `install-dependencies` (`npm install`), `test` (`npm run --workspace=transaction build`), `lint` (`lint-staged`), and `prepare` (`husky install`); a direct read confirmed `"install-dependencies": "npm install"`, superseding the earlier note that this script did not exist.
- No literal scripts `build test`, `build:test`, or `npm install -f` were found in the read `package.json` files; such names should come from CI or the deployment panel.
- The `apps/transaction` package is named `transaction`, version 3.0.0, described as "苏州市区存量房交易网上服务平台", and has standard vue-cli-service scripts `dev`, `dev:platformb`, `build`, `build:platformb`, `preview`, and `report`.
- `vue.config.js` uses `outputDir "dist"`, `assetsDir "static"`, `filenameHashing false`, and dateTime file names (`js/js[name].${dateTime}.js`, `css/[name].${dateTime}.css`, compression above 10240 bytes); because `vue-cli-service build` runs inside `apps/transaction`, the real output is `apps/transaction/dist`, not the repository root.
- On 2026-12-08 the user required the packaged `dist` to be placed at the repository root; `tar ... dist/*` run at the root, where no `dist` exists, failed with "Cannot stat: No such file or directory", and a fresh check in this session also showed the root `dist` inaccessible with exit code 2.

## Deployment Environment and Recent Commits
- On 2026-12-08, `query_env.py` reported no environment record for project 宿迁交易平台G env test, so no test environment was registered at that time.
- On 2026-12-08, local git log showed commit `d9ba75c`: `task 3151 前端【宿找房】首页-资金监管模块：常见问题增加数据过滤，同步管理端增加展示位置字段`.
- On 2026-12-08, local git log showed commit `7bd1a42`: `2763 【宿找房】安全漏洞修复`.
- On 2026-12-08, local git log showed transaction signature commits `5509e9b`: `feat(transaction): 接入请求参数 HmacSHA256 验签` and `177f735`: `refactor(transaction): 验签改为前端硬编码密钥(对齐小程序写法)`.

<!-- MEMORY_FIELDS
{
  "category": "project",
  "name": "suqian_trading_g",
  "source_extraction_id": "439179e3d85b4a9492e35ff8c9c1243f",
  "version": 3,
  "memory_type": "entities"
}
-->