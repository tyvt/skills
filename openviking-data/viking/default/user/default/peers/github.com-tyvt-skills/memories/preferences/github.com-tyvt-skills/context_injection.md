# 摘要
- Prefers memory directory listings to be injected on demand through memory_recall instead of replaying hundreds of listing lines in full at every step.
- Prefers subdirectory instructions to be included once on first entry into a directory, with instruction changes merged once at the start of a turn to avoid breaking prefix caching.
- Prefers trimming long system prompts unrelated to daily work, such as the full Agent Teams text and the present specifications.


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "context_injection",
  "source_extraction_id": "2622c01b5d544801989998dbdaa31c66",
  "version": 1,
  "memory_type": "preferences"
}
-->