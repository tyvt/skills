# Dsh Change Plan Gate（记录）


# Dsh Change Plan Gate
Workflow rule for code, style, search, and build changes in DSH sessions.

## Editing Rules
- The first file landing change in any project or cwd requires `todo_write` to list the plan before the edit is retried.
- `D:/plan/TEMPLATE.md` is a draft plan template with `status: draft`, `human_confirmed: false`, `risk: low`, `review_override: false`, and session/title placeholders.
- The template requires sections for background, verified facts with `file:line` evidence, stepwise implementation, risk and rollback, 验证 plan, and scope.
- Frontend UI, page, style, or interaction tasks require agent-browser real-device 验证 with recording or screenshot evidence, and user confirmation before committing, pushing, or writing back to Zentao; submission questions must not appear in the plan-confirmation round.

## Command Rules
- Local commands, builds, reads, and full-repository searches must use `orchestrate` with `op:"full"`, which generates a command, runs security checks, and executes PowerShell.
- `op:"tool"` only performs text processing and does not execute commands, builds, or file reads.


<!-- MEMORY_FIELDS
{
  "peer_id": "D--repository----------H5",
  "category": "workflow",
  "name": "change_plan_gate",
  "source_extraction_id": "dbad286e927a401f94d965095af406fe",
  "version": 1,
  "memory_type": "entities"
}
-->