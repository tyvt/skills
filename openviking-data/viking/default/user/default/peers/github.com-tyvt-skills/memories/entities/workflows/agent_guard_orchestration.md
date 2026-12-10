# agent guard orchestration（实体记录）


# agent_guard_orchestration

技术记忆（agent_guard_orchestration）。

# Agent Guard And Orchestration
Agent-guard and orchestration gates control broad local search and command execution for the github.com-tyvt-skills workspace.

## Required Execution Path
- To truly execute commands, builds, or local-file searches, use `orchestrate {op:"full"}`; it generates the command, runs security checks, invokes pwsh, and returns exit code, stdout, and stderr.
- `orchestrate {op:"tool"}` only performs text processing and does not execute pwsh; it is not a substitute for command execution.
- When a precise narrow command is truly needed, first reduce the scope to a single file or a single module.
- A broad grep over `D:\plan\skills` was rejected with `ORCHESTRATION_REQUIRED`; the recommendation was to use `orchestrate {op:"full"}` for repository-wide Select-String/rg search.

## Narrowing Rules
- `grep` with no path or with a workspace root is refused; narrow the path to something like `src/views/<module>`.
- Include only one glob pattern, such as `*.{ts,vue}`, when narrowing a grep request.
- If the target directory cannot be identified, first use `mcp__openviking__search(mode=context, detail=abstract)` to locate files.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "workflows",
  "name": "agent_guard_orchestration",
  "source_extraction_id": "dcb8fa0b6b8042968028f6322cb50683",
  "version": 1,
  "memory_type": "entities"
}
-->