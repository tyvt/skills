- Confirm orchestrator capabilities at the start of an audit and use parallel verification batches when available, while keeping result generation and writeback under the main session's control.
- If the orchestrator fast path is rejected or fails, run the selection script directly instead of repeatedly retrying the same form.
- If orchestrator subagents lack native repository tools or OpenViking MCP access, keep code verification in the main session with batched parallel tool calls.
- If using orchestrator subagents for code verification, have them write UTF-8 result files directly to avoid loading large evidence into the main context.
- For large multi-repository verification, prefer deterministic one-pass scripted verification over orchestrator or model-pool fan-out; `op:tool` pwsh cannot run, so use `op:full`.
- When orchestration fails, switch to a different local evidence-collection approach and do not retry the same orchestration form.
- Treat a build-gate failure as a false positive when it is triggered only by audit scripts in the cache directory; do not treat cache scripts as project source and do not rebuild the project baseline.
- In generated verification scripts, avoid trailing backslashes in raw strings and backslashes inside f-string expressions; precompute backslash-containing paths before interpolation or formatting.

<!-- MEMORY_FIELDS
{
  "user": "github.com-tyvt-skills",
  "topic": "audit_verification_delegation",
  "source_extraction_id": "45607c3696cb42cebf8db0fb857cd4b4",
  "peer_id": "github.com-tyvt-skills",
  "version": 2,
  "memory_type": "preferences"
}
-->