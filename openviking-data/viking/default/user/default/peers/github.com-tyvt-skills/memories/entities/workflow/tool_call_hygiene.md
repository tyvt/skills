# tool-call hygiene（记录）
This is the github.com-tyvt-skills rule for recovering from repeated invalid tool calls during exploration or command execution.

## Triggers
- After three consecutive `pwsh` invalid-argument errors, cost-meter reports `INVALID_ARGS` and forbids sending the same call unchanged.
- Missing required parameters are rejected before tool execution, so the next call must use the declared parameter names and a valid JSON object.

## Recovery
- Load `tool-call-hygiene` before retrying; change the tool, parameter names, scope, or command form instead of repeating the same call.
- `pwsh` requires `description` and `command`; `read` requires `file_path`; `skill` requires `name`; orchestrate requires `request`.
- If a file was already read fully, use `offset`/`limit` or grep to target lines instead of another full read.
- Real commands and searches must use orchestrate `op:full`; `op:tool` is only for pure text processing and cannot execute PowerShell or read files.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "workflow",
  "name": "tool_call_hygiene",
  "source_extraction_id": "bf1c4865db0642cd9a6234242a0572d3",
  "version": 1,
  "memory_type": "entities"
}
-->