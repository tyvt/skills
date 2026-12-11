- Requires orchestrate op="full" for commands that actually execute local files, builds, searches, or greps; op="tool" is only for pure text processing and will not run pwsh.
- Local file search such as grep over handoff documents must go through the 编排器, not direct host execution.
- When a narrow command genuinely must be direct, first reduce the scope to a single file or single module.


<!-- MEMORY_FIELDS
{
  "user": "github.com-tyvt-skills",
  "topic": "orchestration_usage",
  "source_extraction_id": "c323b00a77354758a572a18b62312105",
  "peer_id": "github.com-tyvt-skills",
  "version": 2,
  "memory_type": "preferences"
}
-->