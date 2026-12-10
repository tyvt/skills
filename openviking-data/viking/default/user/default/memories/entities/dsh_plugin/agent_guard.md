# agent-guard（实体记录）
DSH local plugin, symlinked from ~/.dsh/ and zero-dependency, injects runtime reminders and guards agent file/command calls through lib/scope.js, lib/rules.js, and lib/index.js.

## Description and maintenance
- Acts as a semi-hard constraint that injects timely reminders to cover AGENTS.md/skill soft-rule misses and moves rules into framework enforcement rather than model compliance.
- Maintained by github.com-tyvt-skills; plugin changes require a DSH Web restart to take effect, otherwise old instances keep old rules (as of 2026-11-11).
- Verification on 2026-11-29T12:21:06+08:00 found scope.js, rules.js, index.js, and ask-guard.js present under ~/.dsh/agent-guard/lib and the description consistent with current state.
- The same change set included skill doc references/dbx.md; on-demand doc reads usually need no restart.

## Guards and warnings
- lib/scope.js (as of 2026-11-10) rejects grep/glob under repository roots, protected containers, and workspace roots, and probes for git repository roots.
- lib/rules.js and lib/index.js add openviking query alias queries→query, P1-5 pwsh POSIX precheck, P1-6 glob path normalization, and P1-7 duplicate whole-read rejection.
- repairPwshAtBrace quotes unquoted @{} in pwsh commands, fixing errors such as git rev-parse @{u}.
- warnPwshBuffering flags `pwsh | Out-String`, returns `pwsh-buffering`, suggests 2>&1 or *> streaming redirection, and leaves the command unchanged.
- Exploration drift rules are enabled:true and mode:'warn', doing accounting only rather than blocking.
- The 2026-11-11 audit added refusal to provide copyable glob/grep templates, duplicate whole-read responses with the prior range and next offset, and auto-filling q0/q1 when ask_user_question lacks an id.

## Verify loop
- lib/rules.js:1017 decideVerifyLoop rejected when one session had more than 12 agent-browser calls or more than 5 Start-Sleep calls; the message was `[verify-loop:BLOCKED] 本轮已调用 agent-browser N 次（阈值 12）`.
- lib/index.js:191-203 getSessionDrift counted by session id and never reset across turns; the model could wrongly expect a reset and end its turn awaiting the user's "继续", which did not unlock it.
- ~/.dsh/reports/agent-guard-ledger.jsonl recorded 2,198 triggers for this gate.
- On 2026-11-24 the user downgraded verify-loop from block to warn, keeping ledger records and warning text but no tool rejection; the change is in ~/.dsh/agent-guard/cordis.patch.yml:115 and takes effect after DSH Web restart.

## Relations
- Works with the dsh-explore exploration-outsourcing skill.
- Other zero-dependency DSH local plugins are dsh-token-guard, dsh-cost-meter, and dsh-orchestrator.

<!-- MEMORY_FIELDS
{
  "category": "dsh_plugin",
  "name": "agent_guard",
  "source_extraction_id": "bfaf4dfb6ba841a69c346dff690a8fa7",
  "version": 4,
  "memory_type": "entities"
}
-->