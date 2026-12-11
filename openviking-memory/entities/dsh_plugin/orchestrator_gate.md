# 编排器 gate
DSH Web 编排器-gate is a local host/网关 tool plugin, sourced at `D:\repository\skills\dsh\编排器-gate`, that intercepts tool calls before execution and pushes heavy work to the 编排器 without auto-forwarding.

## Rules And Config
- `ctx.tools.guard()` runs before every tool call; rejections begin with `[编排器-gate]`, tell the model to switch to `orchestrate`, and are never auto-forwarded; new conversations do not automatically pass through the 编排器.
- Grep at path depth >=2 or inside any `moduleRoots` entry is allowed; repository-root grep such as `.` or `D:\repository\skills` is hard-blocked. 于 2026-12-10, grep/glob against `D:\repository\skills` was rejected as the protected container root or an ancestor; narrow to a concrete subdirectory/pattern and use `mcp__openviking__search` first if the target directory is unknown.
- `blockBuildLint:false` and `blockWholeRead:false` disable build/whole-read blocking; at first startup only `blockRootGrep=true` was enabled, and a real insufficient-depth grep against `D:\repository\skills` was blocked.
- Rule switches are hardcoded in `lib/index.js RULES`, so same-named config fields do not work; defaults are `repoRoots` only `D:\repository\skills`, `moduleRoots` `src/views/` and `dsh/`, `grepMinDepth` 2.
- The plugin follows `DESIGN.md` v9 (design doc `dsh/编排器-gate/DESIGN.md`) and `node selftest.mjs` passed 80 checks; audit on 2026-11-29T10:11:30+08:00 and earlier on 2026-11-26T15:44:51+08:00 marked it valid, with evidence for `ctx.tools.guard`, `blockRootGrep`, `inject=["tools"]`, guard lines in `dsh/agent-guard/lib/index.js` 167/272, and `cordis.patch` in multiple package.json files.

## Deployment And Root Cause
- Deployment uses symlink `~/.dsh/编排器-gate`, web-profile `package.json` dependency `file:../../编排器-gate`, and `dsh.profile.bundles`; it takes effect after a Web restart.
- `pnpm install` instantiates the package as a real `node_modules` copy instead of a symlink, so after source edits run `pnpm install --force` (often `--no-lockfile`) and restart or Web keeps loading the old snapshot.
- Early issue: `export const inject = []` in `lib/index.js` left the plugin inactive and caused cordis errors; it was fixed to `inject=["tools"]` at line 17.
- True 2026-11-12 root cause: `cordis.patch.yml` had a non-inherited Write DENY ACL for `DESKTOP-0AKGC7K\Administrator` on the `projectDir` 编排器 directory, causing pnpm hardlink/copy os error 5, aborted installation, and an old gate copy (10:30, 18937 bytes); Set-Acl removed the Deny, `pnpm install --force --no-lockfile` succeeded, and `node_modules` matched source (21561 bytes).
- The new source (11:13, 21561 bytes, with `rulesFingerprint` startup log) never loaded; six other `file:` plugins reinstalled at 11:44 but the gate missed refresh; after Web restart at 11:52:37 a root grep was blocked, confirming the new gate loaded.

## Validation And Incidents
- A second refresh still found `node_modules` at the 12:33 snapshot; `pnpm install --force --no-lockfile` was rerun in `profiles\web`, and `lib/index.js` hash `183C0EF1…` plus `selftest.mjs` hash `266EEE9B…` matched source.
- The user was asked to restart again and verify through log fingerprint `7d4a5962` and a real interception probe; a real grep against the `D:\repository\skills` root, whose depth was insufficient, was blocked by `[编排器-gate]`.
- 于 2026-11-14, a build command was blocked and required `orchestrate op=full`; that plan's watchdog script was absent from both `.dsh/scripts` and the repository path.
- An `orchestrate op=full` run assigned plan to `cursor/grok-4.7@256k`, `execute(file_reader)` to `workbuddy/glm-5.3-flash`, and `summarize` to `workbuddy/glm-5.3-flash`, recording per-model cost.
- Early commit: `dsh/编排器-gate/` contained five files in commit `9acaf317`, not pushed.

## Relations
- The plugin is a DSH local host tool plugin, works with the `dsh-编排器` plugin, and has design doc `dsh/编排器-gate/DESIGN.md`; the 2026-11-26 audit verdict noted skills-plugin source hits for 编排器-gate, the guard mechanism, and ACL deployment evidence in code/config.


<!-- MEMORY_FIELDS
{
  "category": "dsh_plugin",
  "name": "orchestrator_gate",
  "source_extraction_id": "2266463229434e2e88e7ca8d83c09d57",
  "version": 11,
  "memory_type": "entities"
}
-->