# 摘要
# extract_decisions.py
scripts/memory-pipeline/extract_decisions.py extracts decision and categorized memory candidates from repositories and writes verified records to memory storage.

## Usage
- Supports `--cat` category whitelist validation; invalid values exit with code 2.
- Supports `--only <repo>`, `--dry-run`, `--limit`, and `--selftest` options.
- `main()` passes `cats_filter` and `pending_uris` and runs `verify_written` readback after writing.

## Category Handling
- Only the `bug_root_cause` category path calls `_changed_files(path, sha)`.
- Decision and category write URIs are collected into `pending_uris` for readback.
- `_changed_files` parses git renames and `{old => new}` paths and warns on git-failure fallback.

## Recent Update
- On 2026-12-10, the wiring above was completed, verified, committed as c93b060cf, and pushed to origin/main.
- `--cat config --dry-run` was skipped because the ov search embedding service (LiteLLM/Ollama) was unavailable; offline selftest dual-path assertions covered filtering instead.


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->