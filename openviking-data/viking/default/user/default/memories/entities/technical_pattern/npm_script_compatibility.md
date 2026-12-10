# npm script compatibility（记录）
The 宿迁交易平台G monorepo was made npm-compatible by switching specific scripts and replacing every `workspace:*` dependency protocol with `*`.

## Problem
- npm 10.9.2 with node v22.23.2 resolves root `workspace:*` declarations to `file:` symlinks.
- A workspace member such as `transaction` cannot use `workspace:*` in its own dependencies; npm reports `EUNSUPPORTEDPROTOCOL`.
- The repository ignores lockfiles through `.gitignore:31` `*-lock.*`; no lockfile change was expected.

## Fix
- Root `package.json:15` changed `install-dependencies` from `pnpm install` to `npm install`.
- Root `package.json:16` changed `test` from `pnpm --filter transaction build` to `npm run --workspace=transaction build`.
- `apps/transaction/package.json:16-23` changed 8 dependencies from `workspace:*` to `*`: components, directives, patterns, formatters, permission, request, utils, and styles.
- Root `package.json:26-34` changed 9 dependencies from `workspace:*` to `*`: components, directives, formatters, patterns, permission, request, styles, utils, and views; other scripts such as `dev`, `build`, `build:platformb`, and `packageManager: pnpm@7.16.0` remained unchanged.

## Validation and Workflow
- Acceptance required `npm run install-dependencies` EXIT=0 with workspace symlinks, `npm run test` EXIT=0 with `apps/transaction/dist/index.html`, the expected diff, and a push to `origin/main`.
- Long install/build commands were required to run through the background watchdog at `D:\repository\skills\dsh\scripts\task-watchdog.ps1` with heartbeat polling.
- A clean probe confirmed root `workspace:*` resolves to `file:` symlinks and `*` inside a workspace member creates symlinks.
- On 2026-12-08, local git log showed commit `84a2eb0`: `chore: 新增 install-dependencies 与 test 打包脚本(对齐V2,供CI打包平台调用)`, indicating the scripts were added to align with V2 for the CI packaging platform.
- On 2026-12-08, local git log showed commit `9bc8b68`: `chore: npm 兼容 install-dependencies/test 脚本并将 workspace:* 迁移为 *`.

<!-- MEMORY_FIELDS
{
  "category": "technical_pattern",
  "name": "npm_script_compatibility",
  "source_extraction_id": "439179e3d85b4a9492e35ff8c9c1243f",
  "version": 2,
  "memory_type": "entities"
}
-->