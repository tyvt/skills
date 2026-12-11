# Orchestrate Execution Rule（记录）
This is the github.com-tyvt-skills rule that real command, build, and retrieval execution must use `orchestrate {op:"full"}`.

## Execution Modes
- `orchestrate {op:"full"}` runs generate_command→security_guard→_run_pwsh and returns exit code, stdout, and stderr; use it to actually execute commands, builds, or local-file retrieval/search.
- `orchestrate {op:"tool"}` only performs text processing and does not run PowerShell; the model responds that it has no execution ability, so never use it for builds, commands, or disk reads.
- This rule is globally mandatory; if a narrow command truly needs direct execution, first reduce it to a single file or single module.

## Host Restrictions
- Full-repository or large-directory grep/search must go through the 编排器; the host must not run them directly (编排器-gate / ORCHESTRATION_REQUIRED).
- The recommendation payload calls `orchestrate` with `op:"full"` and a request describing full-repo pattern search returning hit files and line numbers; op:full really runs pwsh Select-String/rg.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "workflow",
  "name": "orchestrate_execution_rule",
  "source_extraction_id": "157fc022edc341ca94b2e53f1b3f5250",
  "version": 1,
  "memory_type": "entities"
}
-->