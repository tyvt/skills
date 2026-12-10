# 摘要
# Dsh Plan Gate
The DSH orchestrator requires an approved plan before any code or style change is written to disk.

## Requirements
- Coding or style changes must produce a plan first; the orchestrator gate blocks writing files before the plan exists.
- Before the first file edit, the session must call `todo_write` listing the planned files and steps as in_progress or pending, then retry the edit.
- Multi-step changes should mark individual steps as in_progress or pending in the `todos` list, with each item carrying `content` and `status`.
- This plan-first rule applies globally across every project and working directory, not just one repository.

## Plan Format
- The plan file has frontmatter with `status: draft`, `human_confirmed: false`, `risk`, `review_override`, `session`, and a one-line title.
- Required sections: cause and effect, verified facts (each with `file:line` evidence), a stepwise implementation table, a risks-and-rollback table, a verification plan, and scope.
- Frontend tasks (UI, page, style, interaction) require agent-browser real-device verification plus recording/screenshot evidence and user confirmation before any git push or ZenTao write-back.
- Commit-type questions must not be raised during the plan-confirmation round.

## Review Submission
- Plans are sent for high-model review through `D:\repository\skills\dsh\langgraph-orchestrator\src\jsonbridge.py` with `op='plan_review'` plus `plan_path`, `session_id`, `workdir`, and `context`.
- An inline PowerShell hashtable with quoted Chinese context failed with a ParserError, so avoid that invocation form.

## Practice
- On 2026-12-08, an attempt to write a `.tmp-browser-repro.sh` file in a repository root was blocked by the gate for lacking a plan before landing; the session reported creating a six-item todo list before any file change.
- Temporary artifacts should not be written inside the project tree; the blocked write targeted a `.tmp-browser-repro.sh` file in the repository root.


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "category": "workflow",
  "name": "dsh_plan_gate",
  "source_extraction_id": "eb40d64555464553b511e1aa0731ae5f",
  "version": 2,
  "memory_type": "entities"
}
-->