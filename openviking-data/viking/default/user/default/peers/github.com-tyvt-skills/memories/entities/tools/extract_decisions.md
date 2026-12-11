# extract decisions.py（实体记录）
Phase2 decision-memory extraction script that uses git log keyword recall, structured drafts, ov semantic dedup, and deterministic writes.

## Location And Setup
- Path: `D:\repository\skills\scripts\memory-pipeline\extract_decisions.py`.
- Reuses `write_memory.py`'s `ov()`, `check()`, and `URI_PREFIX`; reads `config.yaml` keywords/dedup/incremental settings.
- State file `extract_state.json` keeps `done_sha`, `decisions`, and `category_done` keys (each element `f"{sha}:{cat}"` so each sha is written once per category).

## Usage
- `--check` self-checks config/keywords/repo discovery; `--selftest` runs three pure-function tests (recall, dedup, redaction).
- `--only <repo> --dry-run` previews writes; `--only <repo> --wait` and `--wait --limit 20` run with waiting and limits.

## Categories And Issues
- 于 2026-12-10 the user selected three extended categories; decision paths/keys stay unchanged; `bug_root_cause` is one, writing under `viking://user/default/memories/entities/bug_root_cause/`.
- `extract_issue_ids` extracts ZenTao bug/task IDs from commit messages, deduplicates, and sorts numerically; a dry run showed issue=6457 for one entry.
- `classify_categories` lets one commit match multiple categories while decision is handled separately.
- Repeated handoff notes recommend `_write_with_retry` CONFLICT/busy defer and not bumping state on commit failure (extract_decisions.py:223-241, :356-360).


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "tools",
  "name": "extract_decisions",
  "source_extraction_id": "077cec6cf89048e19ef0e3670f63e4a1",
  "version": 1,
  "memory_type": "entities"
}
-->