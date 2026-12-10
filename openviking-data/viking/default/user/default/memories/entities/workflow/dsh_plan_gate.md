# Dsh Plan Gate（记录）


# Dsh Plan Gate
The DSH orchestrator requires an approved plan before code or style changes are written to disk.

## Requirements
- Coding or style changes must produce a plan first; the orchestrator gate blocks file writes before the plan exists.
- Before the first file edit, the session must call `todo_write` with planned files and steps as `in_progress` or `pending`, then retry the edit.
- Multi-step changes must mark individual steps as `in_progress` or `pending`; each todo carries `content` and `status`.
- The plan-first rule applies globally across every project and working directory.
- Structured execution requires an absolute workdir, safe program and args, and shell metacharacters must go through the existing authorization flow.
- Build and lint commands must use `orchestrate` with `op:"full"`; `op:"tool"` only performs text processing and does not run PowerShell.

## Plan Format
- The plan file has frontmatter with `status: draft`, `human_confirmed: false`, `risk`, `review_override`, `session`, and a one-line title.
- Required sections: cause and effect, verified facts with `file:line` evidence, a stepwise implementation table, a risks-and-rollback table, a 验证 plan, and scope.
- Frontend tasks require agent-browser real-device 验证, recording/screenshot evidence, and user confirmation before any git push or ZenTao write-back.
- Commit-type questions must not be raised during the plan-confirmation round.

## Review Submission
- Plans are sent for high-model review through `D:\repository\skills\dsh\langgraph-orchestrator\src\jsonbridge.py` with `op='plan_review'` plus `plan_path`, `session_id`, `workdir`, and `context`.
- An inline PowerShell hashtable with quoted Chinese context failed with a ParserError, so avoid that invocation form.

## Practice
- On 2026-12-08, writing `.tmp-browser-repro.sh` in a repository root was blocked for lacking a plan; the session reported creating a six-item todo list before any file change.
- Temporary artifacts should not be written inside the project tree.
- On 2026-12-10, a direct PowerShell `npm run build:h5` attempt was blocked until the command was routed through `orchestrate` with `op:"full"`.


<!-- MEMORY_FIELDS
{
  "category": "workflow",
  "name": "dsh_plan_gate",
  "source_extraction_id": "84e76a93c3a946c89f81463862ec158a",
  "version": 3,
  "memory_type": "entities"
}
-->