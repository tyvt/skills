# Orchestrate Tool Rules（记录）
The `orchestrate` tool executes local commands and searches in this harness; operation modes and shell scanning are constrained.

## Operation Modes
- Use `orchestrate {op:"full", request:"..."}` to truly execute commands, builds, or file searches; it runs generate_command → security_guard → _run_pwsh and returns exit/stdout/stderr.
- `op:"tool"` only performs pure text processing and does not execute PowerShell; it cannot run builds, commands, or disk reads.
- The rule is globally enforced; for a narrow command, first scope it to a single file or module.

## Shell Scanning Guard
- agent-guard rejects bare recursive listing such as `Get-ChildItem -Recurse` on large directories.
- Use `Get-ChildItem -Path "<dir>" -Filter *.<ext>` for a single-level listing, `-Recurse -Filter *.<ext>` for a scoped recursive search, or `glob{path:"<dir>", pattern:"**/*.<ext>"}`.
- Avoid bare `-Recurse`, `-r`, or `/s` full-tree scans.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "workflow",
  "name": "orchestrate_rules",
  "source_extraction_id": "7df17988babd4ecfb79a3df9bd0e2f8d",
  "version": 1,
  "memory_type": "entities"
}
-->