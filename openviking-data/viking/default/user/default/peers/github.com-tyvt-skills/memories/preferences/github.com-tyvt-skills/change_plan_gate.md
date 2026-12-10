# 摘要
- Before the first code or style change in any project and any working directory, produce a plan through orchestrator-gate using todo_write that lists the files and steps for the round, then retry the write; planless direct edits are rejected by soft orchestration enforcement.
- Multi-step changes should mark individual steps as in_progress or pending in the todos list, with each item carrying content and status.
- The rule has full-project coverage: it applies to any project and any working directory, covering all project repositories rather than only the skills repository whitelist.


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "change_plan_gate",
  "source_extraction_id": "0af25eef097147edba88353b17dda64d",
  "version": 1,
  "memory_type": "preferences"
}
-->