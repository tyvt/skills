- The OpenViking read tool only accepts `viking://` URIs; for local cache files such as `select.json`, use a local file inspector instead.
- When a verification script appears stalled because output is buffered and the repository tree is walked twice, rewrite it lean with flushed output and targeted scans only, avoiding full-tree walks.
- When a local reader or terminal truncates a long index, extract a compact uri/sha/title index with Python, write full URI lists to a cache temp file, and page through bodies by narrow index ranges.

<!-- MEMORY_FIELDS
{
  "user": "github.com-tyvt-skills",
  "topic": "audit_tool_usage",
  "source_extraction_id": "08daaabe5b4046b6a7770d083e2841a6",
  "peer_id": "github.com-tyvt-skills",
  "version": 2,
  "memory_type": "preferences"
}
-->