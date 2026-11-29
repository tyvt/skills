# OpenViking
OpenViking is a content and memory store accessed through the `ov` CLI, MCP tools, and a REST API.

## Interfaces
- The `ov` CLI supports `read` and `write` operations, but `ov write --wait` hangs during embedding.
- MCP `read` works on the audited URIs, while MCP `edit` with `wait=true` timed out during embedding.
- MCP `write` and the `ov` CLI sanitize leaf names containing spaces by changing them to underscores.
- The REST API exposes `/api/v1/content/write`, which accepts the URI in a JSON body, and `/content/read` as a GET endpoint with a URL-encoded URI query parameter.

## URI Handling
- The server normalizes leaf names containing spaces or `~`, so such writes target underscored or extension-less stray files instead of the original URI.
- Space-named leaf URIs and their underscored twins are separate files; the server-side normalization blocks direct write-back to the original space-named URI.
- REST `/content/read` with `raw=true` returns a metadata HTML-comment wrapper, while `raw=false` returns the exact CLI body used for hash checks.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "tools",
  "name": "openviking",
  "source_extraction_id": "bb4cbeaa34964c0e8b440ee9842c0d99",
  "version": 1,
  "memory_type": "entities"
}
-->