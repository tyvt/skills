（技术记忆摘要。）

- The agent-guard rejects broad recursive scans such as bare `Get-ChildItem -Recurse`, `-r`, or `/s` over `~/.openviking`; use a single-level `Get-ChildItem -Path ... -Filter *.<ext>`, or add `-Recurse -Filter *.<ext>` with a specific extension.
- The agent-guard rejects `glob` at a git repository root such as `C:\Users\Administrator\.openviking`; set the `glob` path to a concrete subdirectory and the pattern to `**/*.<ext>` (for example `**/*.vue`), or use `mcp__openviking__search` to locate files first.
- When a tool returns an `[agent-guard]` rejection, copy the guard's suggested narrowed command literally instead of retrying the broad form.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "narrow_file_search",
  "source_extraction_id": "97301ab1e3fe42ee8ebd39d6534d842c",
  "version": 1,
  "memory_type": "preferences"
}
-->