# 摘要
# Changed Files AB Script
scripts/memory-pipeline/changed_files_ab.py is the offline A/B script used to test changed_files ranking value for bug_root_cause memories.

## Validation
- The A/B used 6 samples.
- For the zs-table class, title plus changed-files simulation improved rank from #6 to #2.
- The A/B result supports small-scale validation before exposure of OpenViking retrieval-chain problems.

## Constraints
- Full `entities/` `ov find` often omits anchors from the pool, so A/B anchors should be scoped to `bug_root_cause/` or reranked.
- `changed_files_ab_report.json` is an offline report and should not be committed.



（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "scripts",
  "name": "changed_files_ab",
  "source_extraction_ids": [
    "6be1a7642a2d4ae18b62a6e0154b117c",
    "fbbba6cacc1e435e81bf7a2d040898cd"
  ],
  "version": 1,
  "memory_type": "entities"
}
-->