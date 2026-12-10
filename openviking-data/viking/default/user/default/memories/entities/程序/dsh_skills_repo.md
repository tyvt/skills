# dsh skills repo（实体记录）
DSH skills and plugin repository at D:/repository/skills; runtime directory C:\Users\Administrator\.dsh\skills points to it; audit_status is valid as of 2026-11-27T12:28:29+08:00 because worktree-snapshot, submodule-commit, and memory_audit were confirmed in skills/README.md and dsh/AGENTS.md-100, with repository facts consistent.

## Structure And Plugins
- dsh-token-guard, dsh-cost-meter, dsh-orchestrator, and agent-guard are all symlinked to ~/.dsh/, all zero-dependency; rules, parameters, and upgrade details are in the agent_guard and cost_meter entity cards (as of 2026-11-14).
- On 2026-11-09 there were dsh-context v0.83.0, token-frugal including audit-tokens.mjs, and a new token-optimizer skill; on 2026-11-11 agent-cost-hygiene for large-file/grep protection, zentao-analyzer for a data-query blocking gate, and submodule-commit with commit→build→resolve order were added.
- On 2026-11-26 deploy-dashboard-audit was added as an independent skill (audit_dashboard.py read-only C1-C4 audit plus SKILL.md), soft-linked into the catalog, referenced at README.md:25; agent-guard gained the decideDashboardAudit rule and dashboardAudit=warn configuration.

## Scripts And Rules
- submodule-commit/scripts/git-ab.mjs wraps git rev-list --left-right --count as ahead=X behind=Y (measured ahead=8 behind=0), and SKILL.md steps 0/5 use it (as of 2026-11-11).
- AGENTS.md is a symlink (as of 2026-11-10); on 2026-11-11 it gained pointers to use worktree-snapshot before starting, submodule-commit for commits, and one-command checks when Option 1/2/3 appears, plus the rule to use todo_write before modification, verification, and commit; DBX.md, SKILL.md, and tool-call-hygiene were synchronized; ~/.dsh/AGENTS.md requires plans to be reviewed and manually confirmed before files are modified (as of 2026-11-14).
- zentao-resolve.mjs added --comment-file <path> and --comment-b64 <base64>, kept positional argument compatibility, internally escapes single quotes and removes trailing newlines, eliminating PowerShell quoting problems (audit P5-19).
- On 2026-11-03 tool-call-hygiene/audit.mjs line 27 used UTC toISOString in dayLabel, shifting +08:00 midnight back to the previous day; it was fixed with shanghaiYMD using Asia/Shanghai (explicit date filtering was correct and morning-report.mjs was already correct); commit cfac153 fast-forwarded local main, deleted the worktree, and was not pushed (as of 2026-11-03).

## Commits And Audits
- Key commits, all committed but not pushed unless noted: 86279dd0 (bug6369, 10 files +245/−12), 832ae94a (reasoning 1.5k brake, DBX manual, SKILL slimming, worktree precheck, cost-meter 10k threshold), 0f3f30e5 (bug6401 report increment), bcab4712 (bug6402 P0, ahead origin/main by 1), db769807 (cost-meter bareReasoningEscalate, agent-guard repairPwshAtBrace, agent-cost-hygiene), da9a1757 (agent-guard warnPwshBuffering, zentao-resolve long text via file/base64), and 6e78f365 (session.v4 audit optimization, 13 files +600/−48, including git-ab.mjs and optimization-landing-2026-11-11.md) (as of 2026-11-10/11).
- On 2026-11-26 commit dfabac27 (8 files: README.md, two deploy-dashboard-audit files, and five agent-guard files) was pushed to origin/main, leaving ahead/behind=0/0, unlike earlier commits that were only committed locally.
- The second audit round landed on 2026-11-11 (bug6470-like, distinct from bug6452): 14 modified and 2 new files, including new mcp-gateway/lib/precheck.js; report optimization-landing-2026-11-11-v2.md; token-guard, cost-meter, agent-guard, and mcp-gateway self-tests all passed; the work was not committed or pushed and awaited user choice (commit only, commit and push, or hold); details are in the session event named 会话审计优化项落地 (as of 2026-11-11).
- Session audits: 82f91e66 (64 tools, 86,349 characters), 9bbaca36 (51 steps, 84 tools, only 3 steps accounted, 199,012), bug6401 (43 steps, ~167k), 门户 H5 (23 steps, ~150k), and session.v4.json (bug6452 succeeded but ~158k was wasted on repeated reads, full reads of large files, invalid grep, and self-debate; turn1 left the portal compile failure to turn2) (as of 2026-11-10/11).

## Open Items
- cost-meter's 10k threshold still reports 15k online; the Web deployment needs a restart to apply cordis.patch; dsh/cost-meter/selftest.mjs still has +52 uncommitted lines but passed self-test on 2026-11-11, and the installed copy still needs restart.
- worktree-snapshot/scripts/snapshot.ps1 ran successfully with `main | dirty=5 | 6e166ee91796`; submodule-commit/SKILL.md contains only the 7-step checklist (as of 2026-11-10/11).
- On 2026-11-26 the agent-guard gate still needs a dsh web restart for runtime effect, is in warn grayscale, and should be promoted to block after stabilization; violation registry cleanup (C3=32/C4=7) was not done this round and needs a separate plan (dry-run→apply plus credential backfill).


<!-- MEMORY_FIELDS
{
  "category": "程序",
  "name": "dsh_skills_repo",
  "source_extraction_id": "c72f8502db5a43fc96736d377b31b406",
  "version": 8,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "category": "程序",
  "name": "dsh_skills_repo",
  "source_extraction_id": "c72f8502db5a43fc96736d377b31b406",
  "version": 8,
  "memory_type": "entities"
}
-->