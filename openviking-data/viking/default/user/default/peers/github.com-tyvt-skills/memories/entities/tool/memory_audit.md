# 摘要
# memory_audit.py
Random OpenViking memory audit tool used to select, apply, and summarize memory checks.

## Location
- Script: `D:\repository\skills\scripts\memory_audit.py`.
- Available commands: `select`, `apply`, and `stats`.

## Selection
- `select` accepts `--n`, `--cooldown-days`, and `--dry-run`; the default is 5 memories and a 7-day cooldown.
- Selection generates metadata with `generated_at`, `total_memories`, `eligible`, `picked`, and candidates with `uri`, `cooldown_note`, `frontmatter`, and `body_sha256_16`.

## Application
- `apply` takes a JSON file containing a list or a `results` field.
- Each item uses `uri`, `verdict`, and `note`; verdicts write `audit_status`, `last_checked`, and `verdict_note`.
- `stats` summarizes the global audit state.


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "tool",
  "name": "memory_audit",
  "source_extraction_ids": [
    "0919dc556f97492bbf344762e78a789b",
    "30b348a5fcaf4f46a06ad794dc0e3933"
  ],
  "version": 1,
  "memory_type": "entities"
}
-->