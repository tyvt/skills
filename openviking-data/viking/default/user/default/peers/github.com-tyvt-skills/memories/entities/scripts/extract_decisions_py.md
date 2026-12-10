# extract_decisions.py
Phase 2 script in scripts/memory-pipeline that extracts decision and category memory candidates from Git commits and writes verified records through the ov CLI into memory storage.

## Identity and setup
- Located at D:\repository\skills\scripts\memory-pipeline\extract_decisions.py.
- Argparse description is "Phase 2 decision-memory extraction"; it implements git log keyword recall, structured draft generation, ov semantic deduplication, and deterministic writes by reusing write_memory.py's ov()/check()/URI_PREFIX and config.yaml's keywords/dedup/incremental sections.
- Imports argparse, hashlib, json, re, subprocess, sys, tempfile, time, pathlib.Path, and yaml, plus ov/check/URI_PREFIX from write_memory; it requires PyYAML and exits with code 2 if missing.
- Reads git commit messages and changed files, emits frontmatter memory markdown, and writes verified records through `ov write --from-file --wait`.
- On 2026-12-10 the user selected three categories for extension while decision paths/keys remain completely unchanged.

## CLI and execution
- Flags are --check, --selftest, --only, --dry-run, --wait, --limit (default MAX_PER_REPO=20), and --cat; invalid --cat values exit with code 2.
- --check validates configuration, keywords, and repository discovery without writing and reports repository count, keyword counts, skip count, and first five sample names; check mode asserts EN and ZH are non-empty before discovering repositories.
- --only processes only a specified repository name or group/name, --dry-run only prints commands that would be written, and --wait performs real ov writes; `--only <repo> --wait` and `--wait --limit 20` are real-write examples.
- --selftest runs three pure-function tests for recall, deduplication, and desensitization; its success message reports six checks: recall, skipping, dedup normalization, frontmatter, masking, and dedup echo filtering.
- main() passes cats_filter and pending_uris and runs verify_written readback after writing; normal mode loads state, discovers repositories, processes each one, prints written/skipped counts and a summary, and exits with code 1 after a stderr error if no repositories are found.

## Classification and dedup
- Categories are bug_fix, bug_root_cause, config, and deploy_env, plus decision handled by a separate path; each category has uri_prefix, signals, skip_patterns, and limit from config.yaml.
- config uses skip_patterns '^chore\(version\)' so version-bump commits are not classified as config.
- classify_categories lets one commit hit multiple categories and does not return decision; extract_issue_ids pulls Zentao bug/task ids from 'bug #NNN', Zentao bug/task/story view URLs, and Chinese Zentao task/requirement/bug references, returning sorted numeric IDs.
- Cross-category dedup isolation prefixes dedup keys with the category, so the same commit text yields different keys for bug_fix and config; CLI echo lines such as '0 results' or 'Ranked by relevance' are not dedup hits, and only result-body dedup_key: lines count.
- Only the bug_root_cause category path calls _changed_files(path, sha), which parses git renames and {old => new} paths and warns on git-failure fallback.

## Memory format, state, and history
- Without a category, make_memory keeps the original 5-field decision format and did 'r-aaaaaaaa' with no memory_type or source_issue fields; with a category, did gains a '-bug_fix' suffix and frontmatter gains 'memory_type: bug_fix' and 'source_issue: 40438'.
- check() rejects plaintext sensitive values such as passwords; secrets must use ov_privacy references.
- State keys are done_sha, decisions, category_done, and category_keys; decision keys' semantics are unchanged, category state uses independent keys so it does not pollute historical decision idempotency, and category_done entries are f"{sha}:{cat}" so each sha is written once per category.
- process_repo reads up to 200 git commits per repository, skips SHAs in extract_state.json, writes via `ov write --from-file --wait`, records done_sha and dedup keys, and saves state only when the run is not dry-run.
- On 2026-12-10 the category wiring was completed, verified, committed as c93b060cf, and pushed to origin/main; `--cat config --dry-run` was skipped because the ov search embedding service (LiteLLM/Ollama) was unavailable, and offline selftest dual-path assertions covered filtering instead.


<!-- MEMORY_FIELDS
{
  "category": "scripts",
  "name": "extract_decisions_py",
  "source_extraction_id": "166dea79ada44c2d817b6416e5c448d2",
  "peer_id": "github.com-tyvt-skills",
  "source_extraction_ids": [
    "6be1a7642a2d4ae18b62a6e0154b117c",
    "fbbba6cacc1e435e81bf7a2d040898cd"
  ],
  "version": 6,
  "memory_type": "entities"
}
-->