# extract decisions script（实体记录）
`scripts/memory-pipeline/extract_decisions.py` is the Phase2 decision-memory extractor that turns git-log keyword hits into structured drafts and deterministic writes.

## Pipeline
- Workflow: git log keyword recall -> structured draft -> OpenViking semantic deduplication -> deterministic write.
- It reuses `write_memory.py` functions `ov()`, `check()`, and `URI_PREFIX`, and loads `config.yaml` for keywords, dedup, and incremental settings.
- `ROOT` is the script parent directory; `CFG` is loaded from `config.yaml`; `STATE` is `scripts/memory-pipeline/extract_state.json`.
- `MAX_PER_REPO` is 20; decision signals come from `keywords.decision_signals.en/zh` and skip patterns are compiled from configuration.

## Interface And Categories
- Documented commands include `--check`, `--selftest`, `--only <repo> --dry-run`, `--only <repo> --wait`, and `--wait --limit 20`.
- Extended categories were added on 2026-12-10 for three user-selected categories; decision paths and keys are unchanged.
- `CAT_RULES` are built from `categories`: each rule supplies `uri_prefix`, English and Chinese signals, skip patterns, and a numeric limit.
- `extract_issue_ids()` extracts ZenTao bug/task IDs and sorts them numerically after deduplication.
- `classify_categories()` allows one commit to match multiple categories and handles decisions separately through the existing path.


<!-- MEMORY_FIELDS
{
  "category": "programs",
  "name": "extract_decisions_script",
  "source_extraction_id": "bcb5c01322ec49c78954aa0c5b735d9e",
  "peer_id": "github.com-tyvt-skills",
  "version": 2,
  "memory_type": "entities"
}
-->