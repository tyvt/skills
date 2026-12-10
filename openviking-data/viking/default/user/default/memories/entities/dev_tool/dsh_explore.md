# dsh-explore（实体记录）
dsh-explore is a read-only code exploration skill that delegates unknown-root and batch lookups to subagents, returns file:line hits, and does not modify files.

## Description
- Added on 2026-11-13 in 提交 5ff47355, located in the skills repository at dsh-explore/, and used to outsource host exploration steps to read-only subagents with conclusions of at most 30 lines.
- Works with agent-guard exploration drift interception (M1) and the AGENTS.md exploration discipline update to form the exploration guidance system; unknown-root handling starts by listing directories with pwsh before glob.

## When to Use
- Use for unknown roots or unknown directory depth; AGENTS.md P0-2 says list directories first, then glob.
- Use for batch retrieval of three or more similar objects, which requires fan-out.
- Use when a search is expected to need at least two trial attempts; agent-guard exploration blocks the main session's third same-pattern attempt.
- Prefer parallel workflows or multiple teammates over serial main-session handling when dispatching several objects.

## Usage
- Base directory is C:\Users\Administrator\; resolve relative paths against it, for example dsh\skills\dsh-explore, and load referenced resources only as needed.
- In Team Lead scenarios, use spawn_teammate(context: fresh) with a read-only agent using read/grep/glob/pwsh read-only and no write or command-execution tools.
- The subagent prompt must state the goal, an absolute root that is not the whole repository, and a maximum of 30 output lines.
- Request output with file:line matches, one-line explanations, recommended next narrow commands, and, when nothing is found, "not found with excluded keywords" followed by stopping blind search.
- In orchestrator scenarios without a Team, use orchestrate {op: full} to locate and return only file:line matches and a summary without file modifications.

## Constraints
- Subagent conclusions are limited to 30 lines because longer results become a new round of context pollution.
- After receiving line numbers, the main session uses offset/limit local reads rather than full reads; agent-guard exploration blocks full reads over 300 lines.
- agent-guard exploration rules are fully exempt inside subagent sessions that have header.parentSession, so subagents may trial and error freely.

<!-- MEMORY_FIELDS
{
  "category": "dev_tool",
  "name": "dsh_explore",
  "source_extraction_id": "aefe91f12cd54674b79c76a1da943211",
  "version": 2,
  "source_extraction_ids": [
    "39ba59233ebd4327ab9d0b4f3e677380",
    "42e1814582e74a54ae10bac5d841d934"
  ],
  "memory_type": "entities"
}
-->