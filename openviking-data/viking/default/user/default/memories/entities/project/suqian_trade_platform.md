# Suqian Trading Platform G
The Suqian Trading Platform G repository is a pnpm workspace monorepo for code migration work.

## Configuration
- Root `package.json` sets `packageManager` to `pnpm@7.16.0`.
- Root scripts use `pnpm --filter transaction build` and `pnpm --filter transaction dev`.
- Dependencies use `workspace:*` ranges.

## Repository State
- At the 2026-12-08 exploration, the working directory resolved from `D:\repository\宿迁交易平台G`.
- At that time, git showed commit `93c3e53` with message `init  代码迁移` (`init code migration`) and the displayed status section had no entries.
- A hidden `.dsh` directory was present, and tracked top-level non-source files included `.eslintignore`, `.eslintrc.js`, `.gitignore`, `.npmrc`, `LICENSE`, `README.md`, `gitTool.js`, `package.json`, and `pnpm-workspace.yaml`.

## Findings
- The repository had no `install-dependencies` script, no `build test` script, and no CI config file in the explored paths.
- `.gitignore` ignored `node_modules`, `.pnp`, `.pnp.js`, `coverage`, local env files, `.turbo`, `.vscode`, `/.idea/`, `*-lock.*`, `**/node_modules`, `dist`, `*.zip`, `*.7z`, and `*.rar`.

<!-- MEMORY_FIELDS
{
  "category": "project",
  "name": "suqian_trade_platform",
  "source_extraction_id": "b1cf2e9c22244fffa24714be5957cac9",
  "version": 1,
  "memory_type": "entities"
}
-->