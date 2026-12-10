# 摘要
# dsh-orchestrator-gate plugin
DSH orchestration gateway zero-dependency plugin implemented from design v9 in the 2026-11-12 coding set of four changes.

## Configuration
- Four rules (blockRootGrep, blockWholeRead, blockBillingBypass, blockBuildLint) are hardcoded in lib/index.js RULES; config only retains the global enabled switch and thresholds, and same-named fields do not work.
- 2026-11-12 phase 3 status: all four rules true; repoRoots only D:\repository\skills; moduleRoots src/views/ and dsh/; grepMinDepth=2.
- The plugin is connected through the web profile as file:../../orchestrator-gate, so the running process loads repository source directly; cordis.patch.yml is locked read-only with icacls /deny (W), so the model cannot change enabled.
- Shell wrappers (cmd /c, pwsh -Command, & npm run build, .\build.ps1) are not intercepted; they are only counted as shellWrapped and written to a warning log.

## Boundaries and exemptions
- The gate is interception-based, not routing-based: it blocks matched calls and suggests orchestrate instead of auto-forwarding; on 2026-11-12 the user confirmed this stays unchanged.
- M1 exemption: orchestrate runs in the independent Magpie process PID 21580 outside this guard; in-process subcontexts (delegationDepth>0) are allowed; a 47KB whole read was not blocked because token-guard blocks only >300 lines.
- With passThroughSubagents:true and isSubagent, decideInterception returns null and unconditionally allows the subagent.
- Known boundary: single-file eslint followed by a pipe or compound command is misblocked as a "non-absolute path" because of multiple tokens; a clean single-file command is allowed.

## Status and restarts
- Root fix: lib/index.js line 465 had an empty inject value preventing activation; it was fixed to inject=['tools'].
- Restart sequence: PID 21876 -> 15188 (10:23:17) -> 16488 (10:30:47, all four rules true) -> 26124 (11:16:36, latest user restart); both lib/index.js copies are synchronized and hash-identical.
- Phase 3 enabled blockBuildLint: npm run build, tsc -b, and eslint . are blocked while single-file eslint is allowed; the plugin has zero dependencies and no build, validation is selftest, and DSH Web must be restarted after changes.
- Local unpushed commits: 9acaf317 -> 82f4e405 -> 845d7f7c ("feat(orchestrator-gate): enable billing/whole-read/build three hard gates").
- Early bun gap work added bun/bunx to BINS, made classifyBuild treat bun run the same, and added typecheck/tsc/vue-tsc to FULL_SCRIPTS; selftest went 76 -> 99 -> back to 80.

## Validation and P1/P2 fixes
- User testing showed grep at D:\repository\skills\scripts (depth 1) was blocked by [orchestrator-gate], proving activation; mine/index.vue (356 lines) whole read was not blocked because thresholds are byte-based (ordinary 40KB, .vue 60KB), so <60KB is allowed.
- Restart verification showed source_fingerprint=56cca912 (expected); mandatory repo-root grep produced [orchestrator-gate], and mandatory npm run typecheck reached npm and reported Missing script, proving P2 fallback.
- DESIGN section 10.3 three-stage checklist (commit 77631cdd) was used after restart validation and includes stop-loss conditions.
- orchestrator-gate/lib/index.js reason() rejection hints were expanded to state that commands must use op:full (real _run_pwsh), op:tool only performs text processing and does not execute pwsh; the grep hint was changed to say real execution uses Select-String/rg and returns matches.
- langgraph-orchestrator/config.yaml pwsh tool description gained an [Important] note that real execution happens only in op:full, not op:tool; validation showed orchestrator-gate selftest.mjs passed 110 checks, config.yaml was valid, model pools unchanged, and both reversible text changes needed no Web restart.



（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "category": "software_project",
  "name": "dsh_orchestrator_gate",
  "source_extraction_id": "126e610f4e3542618cf613d408628d6e",
  "peer_id": "github.com-tyvt-skills",
  "version": 11,
  "source_extraction_ids": [
    "332e369bf5ca4911a5443bdf9f79858a",
    "59ba77e834ba48e29c1af7eb9003e38a"
  ],
  "memory_type": "entities"
}
-->