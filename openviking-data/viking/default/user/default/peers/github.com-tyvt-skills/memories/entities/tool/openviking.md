# OpenViking
OpenViking is a memory store and CLI used in scheduled memory audits for writing and verifying memory records.

## Behavior
- `ov write --wait` performs per-URI read, write, and verify steps and can be slow because each write triggers embedding.
- URI filenames containing spaces are normalized to underscores on write, so reading back the original URI can return null even though the write occurred.

## Audit Usage
- During the 2026-11-28 audit, 43 of 45 verdicts were applied and 2 URIs with spaces were skipped after read-back verification failed.
- For slow apply jobs, progress can be checked through audit log update times and recent entries.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "tool",
  "name": "openviking",
  "source_extraction_id": "940f6afa2e9a41a98bae423635566751",
  "version": 1,
  "memory_type": "entities"
}
-->