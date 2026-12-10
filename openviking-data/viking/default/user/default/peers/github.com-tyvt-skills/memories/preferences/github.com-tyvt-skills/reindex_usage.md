# 摘要
- The content reindex endpoint is `POST /api/v1/content/reindex`; `ReindexRequest` requires `uri` and defaults to `mode=vectors_only`, `force=false`, `wait=true`, `recursive=true`, `tag_mode=replace`, with optional `tags`.
- Reindex in `vectors_only` mode does not overwrite sidecar content: after reindexing `viking://user/default/memories/`, the Chinese sidecar description survived intact.
- Do not reindex a whole large tree: reindexing `viking://user/default/memories/` hit a cursor cap ("ended after 4978 of 7120 records"); scope reindex per-URI or in small batches.


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "reindex_usage",
  "source_extraction_id": "4ddd0c2a09ec42aeb63ff8004344dd71",
  "version": 1,
  "memory_type": "preferences"
}
-->