# extract decisions.py（实体记录）
`extract_decisions.py` is a memory-pipeline script at `D:/repository/skills/scripts/memory-pipeline/extract_decisions.py` that extracts decision and category memories from git logs into OpenViking.

## Purpose and Inputs
- It performs Phase2 decision-memory extraction: git log keyword recall, structured drafts, `ov` semantic deduplication, and deterministic writes.
- It reuses `write_memory.py` helpers `ov()`, `check()`, and `URI_PREFIX`, requires PyYAML, and loads `config.yaml` from the script directory.
- Decision signals come from `keywords.decision_signals` with English and Chinese terms, while `skip_patterns` excludes version, docs, and formatting commits.
- Extended categories load from `config.yaml` and were selected by the user on 2026-12-10; decision paths and deduplication are unchanged.

## CLI and Behavior
- Documented usages include `--check`, `--selftest`, `--only <repo> --dry-run`, `--only <repo> --wait`, and `--wait --limit 20`.
- `--wait` triggers actual writes, while `write_memory.ov()` omits `--wait` to avoid server semantic-processing false timeouts.
- `--cat` validates a whitelist against `CAT_RULES` plus `decision`; `--only` accepts a repo name or `group/name`.
- `MAX_PER_REPO` is 20; `extract_issue_ids()` extracts ZenTao bug/task IDs and sorts them numerically; `classify_categories()` can assign multiple categories.

## Relations
- `write_memory.py` builds the write URI as `URI_PREFIX + decision_id + ".md"` and verifies writes by reading the URI back.
- In dry-run mode the script prints `ov write ... --from-file ... --wait` instead of writing.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "script_doc",
  "name": "extract_decisions_script",
  "source_extraction_id": "7f4943599dea488c93ac759754741e92",
  "version": 1,
  "memory_type": "entities"
}
-->