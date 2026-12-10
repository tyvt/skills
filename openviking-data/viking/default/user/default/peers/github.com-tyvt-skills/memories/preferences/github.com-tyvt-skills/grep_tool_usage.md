# 摘要
- When using grep through agent-guard, always specify a narrow `path` such as `src/views/<module>`; a missing path or a path pointing to the workspace root is rejected.
- Pass the search pattern with only one `include` glob, for example `*.{ts,vue}`.
- If the target directory cannot be determined, first locate files with `mcp__openviking__search` using mode=context and detail=abstract instead of grepping the whole repository.


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "grep_tool_usage",
  "source_extraction_id": "4cddc326202d491491688308bca4791e",
  "version": 1,
  "memory_type": "preferences"
}
-->