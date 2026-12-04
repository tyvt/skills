- For morning session-review analyses, use the `session_projcache` metadata cache; each session JSON exposes fields at `record.rows.<field>.val`, and sessions for a target date can be selected by file mtime.
- context-mode exposes no `session_search` tool and has an empty knowledge base; locate tool/gate failures by scanning session metadata JSONs directly (`failedAttempt:true`, non-empty `llmRetry`, and explicit failure strings such as FS_EDIT_NOT_FOUND/INVALID_ARGS/STALL) instead of relying on context-mode to search session history.
- The literal token "failed" appears in every session file as the schema field `failedAttempt`; filter on its actual boolean value to avoid false positives, and separate business-domain error-description text from genuine tool/gate failures.
- Keep such analyses read-only: write temporary parser scripts outside the project in a temp dir, make no project edits, commits, Zentao writebacks, or notifications, and clean up temp artifacts afterward.
- If the read/explore gate blocks reading a self-created temp analysis file, print the needed snippets via Python UTF-8 stdout rather than forcing a gated read.
- Compute token cost as cache_read * 0.1 + cache_miss + output * 4 and cache hit rate from miss/read counts; flag any single session above 20% of total tokens or abnormally high step counts (for example, a single bug-view task taking about 399 steps).

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "session_review_workflow",
  "source_extraction_id": "fb24fc1df8b44205b908ddad27cdcfc6",
  "version": 1,
  "memory_type": "preferences"
}
-->