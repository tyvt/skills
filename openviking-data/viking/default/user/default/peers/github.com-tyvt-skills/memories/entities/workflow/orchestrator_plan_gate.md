# Orchestrator plan gate（记录）
This is a github.com-tyvt-skills workflow rule that requires a plan before the first file-modifying change in any project or working directory.

## Trigger
- Encoding/style changes must have a plan before they are written to disk.
- The gate applies globally to any project and any current working directory before the first file modification.
- Writing `D:\plan\skills\HANDOFF-CHAIN-bug_root_cause消费层与小批提取-hop196-20261211-0016.md` was blocked because `todo_write` had not been used in this session.

## Compliance
- Call `todo_write` first with todos listing the files or steps to change, using in_progress and pending statuses for multi-step changes.
- Retry the failed write/edit after the todo list has been created.
- Build-gate is not applicable when only a plan handoff document is changed and no repository production code is modified.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "workflow",
  "name": "orchestrator_plan_gate",
  "source_extraction_id": "da597fbee7384a3fadd96619cb65aced",
  "version": 1,
  "memory_type": "entities"
}
-->