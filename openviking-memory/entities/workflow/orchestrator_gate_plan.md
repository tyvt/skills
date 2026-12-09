# Orchestrator Gate Plan-Before-Write Rule
A global orchestrator gate blocks the first file-writing change in a session until a written plan has been produced with `todo_write`.

## Rule
- On 2026-12-08, an attempt to write `D:\repository\苏住房防汛C端\.tmp-browser-repro.sh` was blocked with `[orchestrator-gate] 编码/样式改动必须先出计划，再落盘` ("coding/style changes must produce a plan before landing").
- The gate requires calling `todo_write` with a `todos` list (items with `content` and `status` such as `in_progress`/`pending`) before retrying the edit; multi-step changes should mark steps in_progress/pending.
- Scope is project-wide and cwd-independent: any project and any cwd requires a plan before the first landing change in the session.

## Practice
- The session responded by creating a 6-item todo list (6 pending, 1 in progress) before any file change.
- Temporary artifacts should not be written inside the project tree; the blocked write targeted a `.tmp-browser-repro.sh` file in the repository root.

<!-- MEMORY_FIELDS
{
  "category": "workflow",
  "name": "orchestrator_gate_plan",
  "source_extraction_id": "75c47ab555fd4bdb9394e44a5b6d9c77",
  "version": 1,
  "memory_type": "entities"
}
-->