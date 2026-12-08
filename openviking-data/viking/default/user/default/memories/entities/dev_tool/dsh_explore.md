# Dsh-Explore
dsh-explore is a read-only code-exploration skill that outsources unknown-root searches and batch lookups to subagents, returning file:line hits without modifying files.

## When To Use
- Unknown root or unknown hierarchy code location (AGENTS.md P0-2: list directories first, then glob).
- Batch retrieval of 3 or more similar objects, which requires forced fan-out.
- Searches estimated to need at least 2 trial-and-error attempts; agent-guard·exploration blocks the main session's 3rd same-pattern attempt.

## Usage
- Base directory is C:\Users\Administrator\; resolve relative paths against it (for example dsh\skills\dsh-explore) and load referenced resources only as needed.
- Team Lead scenario: spawn_teammate (context: fresh) with a read-only exploration agent (read/grep/glob/pwsh read-only, no writes or command-execution tools); the prompt must state the target, an absolute root (not the whole repo), and output of at most 30 lines with file:line, a one-line note, and a recommended next narrow command; if nothing is found, write "not found plus excluded keywords" and stop blind searching.
- Dispatch multiple objects in parallel via workflow or multiple teammates rather than serializing in the main session.
- Orchestrator scenario (no Team): use orchestrate {op:"full"} with a request to only locate and return file:line plus summary, without modifying files.

## Constraints
- Subagent output must be at most 30 lines; overlong conclusions become a new round of context pollution.
- The main session uses local reads with offset/limit after getting line numbers, not full reads (agent-guard·exploration blocks full reads over 300 lines).
- agent-guard exploration rules are fully exempt in subagent sessions (header.parentSession present), so agents may freely trial-and-error.

<!-- MEMORY_FIELDS
{
  "category": "dev_tool",
  "name": "dsh_explore",
  "source_extraction_id": "aefe91f12cd54674b79c76a1da943211",
  "version": 1,
  "memory_type": "entities"
}
-->