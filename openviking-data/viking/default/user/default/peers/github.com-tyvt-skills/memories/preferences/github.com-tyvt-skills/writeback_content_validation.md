# 摘要
- When validating ov writeback content, tool output can redact password values to `[REDACTED]` in display while the real bytes differ (the real text was `password=null`); print the ord() sequence of the line tail to recover the actual bytes before fixing assertions.
- Before translating or replacing a numbered memory block, read that block's real source content first; do not reuse adjacent block content when a read fails at a guard threshold (nat422 was mistakenly filled from 424's content and was actually a visit-log tracking doc, not zhi2-maintenance).
- When an edit-preflight is BLOCKED because old_string is not on disk, grep -n the key fragment to get the real line number, read the local offset/limit to get the true on-disk text, and use that as old_string; masked or redacted lines must use the disk truth rather than a guess from the mask.


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "user": "github.com-tyvt-skills",
  "topic": "writeback_content_validation",
  "source_extraction_id": "6f0e8ea0097041cc8556cc22448343fc",
  "peer_id": "github.com-tyvt-skills",
  "version": 2,
  "memory_type": "preferences"
}
-->