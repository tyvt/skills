# 摘要
- Full-repository or large-directory grep is blocked by an orchestrator gate; switch to `orchestrate {op:"full"}` with an explicit request so pwsh Select-String/rg actually runs, and do not use op:"tool" for file search.
- Before the first code or style edit in a session, create a `todo_write` plan listing the files and steps (in_progress/pending), then retry the edit; the edit gate rejects the first write when no plan exists in the session.
- When a full-repo grep is gated, a paged read of the single relevant file is allowed without orchestration as a fallback.
- The orchestrator-gate is active for repeated reads: after 5 consecutive reads of same-type objects it blocks and prompts switching to fanout via spawn_teammate, workflow, or orchestrate {op:"full"}; the counter resets after each trigger and continued serial reads are blocked again.


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "user": "github.com-tyvt-skills",
  "topic": "tool_gates",
  "source_extraction_id": "d0652343f0044b46a8f13e0c73473dbe",
  "peer_id": "github.com-tyvt-skills",
  "version": 2,
  "memory_type": "preferences"
}
-->