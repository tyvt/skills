# 编排器-gate planning rule
github.com-tyvt-skills requires an explicit todo_write plan before any coding or style change is written to disk; otherwise 编排器-gate blocks the write or edit.

## Rule Scope
- Applies to all coding or style changes before the first modification is written to disk.
- Applies across all projects and any working directory; no project or directory is exempt, and it is not limited to the skills repository whitelist.
- The plan must be created with todo_write and must list the files and steps to be changed for the current round.
- Multi-step changes must mark each step in_progress or pending, with content and status on every todo item.

## Gate Behavior
- On a first write without a plan, 编排器-gate reports that coding or style changes require a plan before landing.
- The error prompts the agent to call `todo_write {todos:[...]}` before retrying the write.
- Without a todo_write plan, direct changes are rejected by the soft orchestration constraint.

## Recovery
- Create the todo_write plan first, then retry the original write or edit; this has repeatedly allowed the work to continue.
- Do not abandon the landing attempt solely because of this gate error; supplement the plan and retry.

## Recorded Occurrences
- hop42, hop83, and hop115 handoff document writes were blocked for lacking a plan and continued after a todo_write plan was added.
- 于 2026-12-10, the hop135 session had a hop134 handoff document write rejected for lacking a plan.
- 于 2026-12-10, the hop146 session had the bug_root_cause consumption-layer and small-batch-extraction handoff document write blocked by 编排器-gate.
- 于 2026-12-10, the hop150 session had the same handoff document write blocked again; after adding a todo_write plan, it wrote D:\plan\skills\HANDOFF-CHAIN-bug_root_cause消费层与小批提取-hop150-20261210-2251.md and created the hop151 schedule.
- 于 2026-12-10, writing D:\plan\skills\HANDOFF-CHAIN-bug_root_cause消费层与小批提取-hop153-20261210-2256.md was blocked because the session had not used todo_write.


<!-- MEMORY_FIELDS
{
  "category": "workflow",
  "name": "orchestrator_gate_rule",
  "source_extraction_id": "9281e78c6072435aa9fb8a658dde40b2",
  "peer_id": "github.com-tyvt-skills",
  "version": 7,
  "memory_type": "entities"
}
-->