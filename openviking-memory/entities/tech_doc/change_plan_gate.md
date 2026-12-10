# change plan gate（实体记录）


# change_plan_gate

技术记忆（change_plan_gate）。

# Plan Gate Before Code Changes
Global orchestrator rule recorded on 2026-12-09: every code or style change requires a plan and todo list before being written to disk.

## Rule
- Code or style changes must first produce a plan before they are written.
- Before the first change, it is mandatory to call `todo_write` with the round's tasks, mark multi-step work as `in_progress` or `pending`, and retry the edit afterward.
- Coverage is global: it applies to any project and any working directory, not only the estate-manage repository.

## Practical Application
- On 2026-12-09, the gate blocked writing `D:\plan\estate-manage\self-decision-range-compat-20261209.md` until a plan and `todo_write` existed.
- For Java projects such as estate-manage, the compile baseline is Maven (`mvn.cmd -pl zhi2-autonomy/zhi2-autonomy-server -am install -DskipTests`), not npm.


<!-- MEMORY_FIELDS
{
  "category": "tech_doc",
  "name": "change_plan_gate",
  "source_extraction_id": "84e76a93c3a946c89f81463862ec158a",
  "version": 3,
  "memory_type": "entities"
}
-->