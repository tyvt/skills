# orchestrator-gate（实体记录）
DSH Web gateway plugin intercepts tool calls before execution and forces heavy work to orchestrator; source is at D:\repository\skills\dsh\orchestrator-gate.

## Rules And Config
- ctx.tools.guard() runs before every tool call; rejections start with `[orchestrator-gate]`, tell the model to switch to orchestrate, and are never auto-forwarded.
- Grep at path depth >=2 or inside any moduleRoots entry is allowed; repository-root grep such as `.` or D:\repository\skills is hard-blocked.
- blockBuildLint:false and blockWholeRead:false disable build/whole-read blocking; at first startup only blockRootGrep=true was enabled.
- Rule switches are hardcoded in lib/index.js RULES, so same-named config fields do not work; the plugin follows DESIGN.md v9 and node selftest.mjs passed 80 checks.
- Defaults: repoRoots only D:\repository\skills; moduleRoots src/views/ and dsh/; grepMinDepth 2.

## Deployment
- Deployment uses symlink ~/.dsh/orchestrator-gate, web-profile package.json dependency file:../../orchestrator-gate, and dsh.profile.bundles; it takes effect after a Web restart.
- pnpm install instantiates the package as a real node_modules copy instead of a symlink; after source edits, run pnpm install --force and restart or Web keeps loading the old snapshot.

## Root Cause And Fix
- Early cause: lib/index.js exporting `export const inject = []` left the plugin inactive and caused cordis errors; it was fixed to inject=["tools"] at line 17.
- True 2026-11-12 cause: cordis.patch.yml carried a non-inherited Write DENY ACL for DESKTOP-0AKGC7K\Administrator, so pnpm hardlink copying failed with os error 5, installation aborted, and node_modules kept the old gate copy (10:30, 18937 bytes).
- The new source (11:13, 21561 bytes, with rulesFingerprint startup log) never loaded; the other six file: plugins reinstalled successfully at 11:44, but gate missed the refresh.
- Set-Acl removed the Write DENY; pnpm install --force --no-lockfile succeeded and node_modules matched the source hash (21561 bytes).
- After a Web restart at 11:52:37, a repository-root grep was blocked with `[orchestrator-gate]`, confirming the new gate loaded.

## Validation And Commit
- A second refresh found node_modules still at the 12:33 snapshot; pnpm install --force --no-lockfile was rerun in profiles\web, and lib/index.js hash 183C0EF1… plus selftest.mjs hash 266EEE9B… matched source.
- The user was asked to restart again and verify through log fingerprint 7d4a5962 and a real interception probe.
- A real grep against D:\repository\skills root, whose depth was insufficient, was blocked by `[orchestrator-gate]`.
- An orchestrate op=full run assigned plan to cursor/grok-4.7@256k, execute(file_reader) to workbuddy/glm-5.3-flash, and summarize to workbuddy/glm-5.3-flash, recording per-model cost.
- Early commit: dsh/orchestrator-gate/ contained five files in commit 9acaf317, not pushed; audit status was valid on 2026-11-29T10:11:30+08:00 after confirming ctx.tools.guard, blockRootGrep, inject=["tools"], and selftest.mjs.


<!-- MEMORY_FIELDS
{
  "category": "DSH插件",
  "name": "orchestrator_gate",
  "source_extraction_id": "7aa52e073fbd4aa68ed58d66be018390",
  "version": 10,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "category": "DSH插件",
  "name": "orchestrator_gate",
  "source_extraction_id": "7aa52e073fbd4aa68ed58d66be018390",
  "version": 10,
  "memory_type": "entities"
}
-->