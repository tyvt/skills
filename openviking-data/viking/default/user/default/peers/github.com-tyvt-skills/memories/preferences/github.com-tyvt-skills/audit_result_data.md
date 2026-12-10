# 摘要
- When apostrophes in verdict notes break Python string literals while generating `result.json`, put verdicts and notes in a separate UTF-8 JSON data file and combine it programmatically with URIs and SHAs pulled directly from `select.json` to avoid transcription errors.
- Generate `result.json` programmatically from `select.json` by reading URIs and hashes directly; key verdicts by candidate index to avoid URI, hash, or index transcription errors.
- If apply writebacks report widespread `reread_failed` or NOT_FOUND skips, compare `result.json` URIs against the exact URIs in `select.json` keyed by sha; hand-guessed URIs and space-to-underscore normalization create false skips, so rebuild the retry file with exact source URIs and retry only the skipped items.
- When the current `select.json` has been regenerated and has zero URI overlap with the audited `result.json` batch, treat `select.json` as a stale artifact; rely on the handoff document and `result.json`, and do not rerun selection or already-applied writebacks.
- Before writing the final result file, stop any background verification tasks still running.


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "user": "github.com-tyvt-skills",
  "topic": "audit_result_data",
  "source_extraction_id": "ce2710bfda4d4539b11cc1c59960cecd",
  "peer_id": "github.com-tyvt-skills",
  "version": 2,
  "memory_type": "preferences"
}
-->