（技术记忆摘要。）

- Write back with `ov_apply_trans.py`: run a dry run first, then `--apply`; the API path POSTs `{uri, content, mode:"replace", wait:false}` to `/api/v1/content/write`, while URIs containing `/sessions/` or non-ASCII characters are written directly to the live store on disk; `trans_status.jsonl` records done URIs for resume.
- Write back with body text and no `MEMORY_FIELDS`; API writes use `wait=False` per URI followed by one final reindex; API reads use GET with content in the `result` field and no more than 5 consecutive pages.
- Avoid forced reindex when a lock conflict exists; rely on write auto-indexing and retry reindex when the lock is free.
- For writebacks where semantic processing may falsely time out, submit `ov write --from-file` without `--wait`, collect pending URIs, and confirm landing by readback instead of blocking on the submit call.


<!-- MEMORY_FIELDS
{
  "user": "github.com-tyvt-skills",
  "topic": "translation_writeback",
  "source_extraction_id": "c4fd3e5143f14fa09de87bb9e94f95a1",
  "peer_id": "github.com-tyvt-skills",
  "version": 2,
  "memory_type": "preferences"
}
-->