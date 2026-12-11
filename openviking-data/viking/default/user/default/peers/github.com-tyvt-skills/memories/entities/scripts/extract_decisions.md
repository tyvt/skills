# extract decisions.py（实体记录）
`extract_decisions.py` lives in `D:\repository\skills\memory-pipeline\` and extracts decisions from git history; its v3 extension added offline-stubbed self-tests that use no network and write no disk state.

## Self-Test Coverage
- Stubs `_git`, `ov`, `is_decision`, `classify_categories`, `_ov_search_dup`, `check`, and `_write_commit` so tests run offline without touching disk state.
- Verifies `_changed_files` parses renames, spaced paths, and merge-style entries, and falls back to empty output on merge commits or git failures.
- Verifies `parse_cat_filter`: None stays None, "bug_fix, config" splits into two categories, "decision" yields one, and "bogus" raises ValueError.
- Verifies `cats_filter` dual-path filtering, `pending_uris` collection, and decision dry-run snapshots through `process_repo`.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "scripts",
  "name": "extract_decisions",
  "source_extraction_id": "e67b04a723c746bdb5b78ebfea9eca56",
  "version": 1,
  "memory_type": "entities"
}
-->