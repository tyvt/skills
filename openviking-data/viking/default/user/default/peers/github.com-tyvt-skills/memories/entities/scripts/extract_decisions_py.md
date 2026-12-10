# extract decisions.py（实体记录）
Phase 2 script in scripts/memory-pipeline that extracts decision and category memory candidates from Git commits and writes verified records through the ov CLI into memory storage.

## Identity And Setup
- Located at D:\repository\skills\scripts\memory-pipeline\extract_decisions.py; argparse description is "Phase 2 decision-memory extraction"; reads git commit messages and changed files and emits frontmatter memory markdown.
- Implements git log keyword recall, structured draft generation, ov semantic deduplication, and deterministic writes by reusing write_memory.py's ov()/check()/URI_PREFIX and config.yaml's keywords/dedup/incremental sections.
- Imports argparse, hashlib, json, re, subprocess, sys, tempfile, time, pathlib.Path, yaml, plus ov/check/URI_PREFIX from write_memory; requires PyYAML and exits 2 if missing.
- 于 2026-12-10 the user selected three categories for extension while decision paths/keys remain completely unchanged.

## CLI And Execution
- Flags are --check, --selftest, --only, --dry-run, --wait, --limit (default MAX_PER_REPO=20), --cat; invalid --cat exits 2.
- --check validates config, keywords, and repository discovery without writing; reports repository count, keyword counts, skip count, first five sample names; asserts EN and ZH non-empty before repository discovery.
- --only processes a repository name or group/name; --dry-run prints would-be write commands; --wait performs real ov writes; examples are `--only <repo> --wait` and `--wait --limit 20`.
- --selftest runs three pure-function tests for recall, deduplication, desensitization; success message reports six checks: recall, skipping, dedup normalization, frontmatter, masking, dedup echo filtering.
- main() passes cats_filter and pending_uris and runs verify_written readback after writing; normal mode loads state, discovers repos, processes each, prints written/skipped counts and summary, and exits 1 after stderr if no repositories found.

## Classification And Dedup
- Categories are bug_fix, bug_root_cause, config, deploy_env, plus decision handled separately; each has uri_prefix, signals, skip_patterns, and limit from config.yaml.
- config uses skip_patterns '^chore\(version\)' so version-bump commits are not classified as config.
- classify_categories lets one commit hit multiple categories and does not return decision; extract_issue_ids pulls Zentao bug/task ids from 'bug #NNN', Zentao bug/task/story view URLs, and Chinese Zentao task/requirement/bug references, returning sorted numeric IDs.
- Cross-category dedup prefixes keys with the category, so identical commit text yields different bug_fix/config keys; CLI echo lines '0 results'/'Ranked by relevance' are not hits; only result-body dedup_key: lines count.
- Only bug_root_cause calls _changed_files(path, sha), parsing git renames and {old => new} paths and warning on git-failure fallback.

## Format, State, And History
- Without a category, make_memory keeps original 5-field decision format and did 'r-aaaaaaaa' with no memory_type/source_issue fields; with a category, did gains a '-bug_fix' suffix and frontmatter gains 'memory_type: bug_fix' and 'source_issue: 40438'.
- check() rejects plaintext sensitive values such as passwords; secrets must use ov_privacy references.
- State keys are done_sha, decisions, category_done, category_keys; decision keys are unchanged, category state uses independent keys so historical decision idempotency is not polluted, and category_done entries are f"{sha}:{cat}" so each sha is written once per category.
- process_repo reads up to 200 git commits per repository, skips SHAs in extract_state.json, writes via `ov write --from-file --wait`, records done_sha and dedup keys, and saves state only when not dry-run.
- 于 2026-12-10 category wiring was completed, verified, committed as c93b060cf, and pushed to origin/main; `--cat config --dry-run` was skipped because the ov search embedding service (LiteLLM/Ollama) was unavailable; offline selftest dual-path assertions covered filtering.


<!-- MEMORY_FIELDS
{
  "category": "scripts",
  "name": "extract_decisions_py",
  "source_extraction_id": "1b2930961430444bb1cdb7a6eb3f65be",
  "peer_id": "github.com-tyvt-skills",
  "source_extraction_ids": [
    "6be1a7642a2d4ae18b62a6e0154b117c",
    "fbbba6cacc1e435e81bf7a2d040898cd"
  ],
  "version": 8,
  "memory_type": "entities"
}
-->