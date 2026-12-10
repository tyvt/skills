# orchestration usage（实体记录）


# orchestration_usage

技术记忆（orchestration_usage）。

- Requires orchestrate op="full" for commands that actually execute local files, builds, searches, or greps; op="tool" is only for pure text processing and will not run pwsh.
- Local file search such as grep over handoff documents must go through the orchestrator, not direct host execution.
- When a narrow command genuinely must be direct, first reduce the scope to a single file or single module.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "orchestration_usage",
  "source_extraction_id": "10d5dcd597654b4495261b7346b34960",
  "version": 1,
  "memory_type": "preferences"
}
-->