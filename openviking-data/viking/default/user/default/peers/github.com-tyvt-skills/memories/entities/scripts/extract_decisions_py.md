# extract decisions.py（实体记录）
Phase 2 script in `scripts/memory-pipeline` extracting decision and category memory candidates from Git commits and writing verified records through the ov CLI.

## Setup And CLI
- Located at `D:\repository\skills\scripts\memory-pipeline\extract_decisions.py`; argparse description "Phase 2 decision-memory extraction"; reads commit messages/changed files and emits frontmatter markdown.
- Imports argparse, hashlib, json, re, subprocess, sys, tempfile, time, pathlib.Path, yaml, and ov/check/URI_PREFIX from write_memory; PyYAML is required and missing exits 2.
- ROOT is the script parent; CFG loads config.yaml via yaml.safe_load; STATE is scripts/memory-pipeline/extract_state.json; decision signals come from keywords.decision_signals.en/zh; skip patterns compile from config.
- Reuses write_memory.py's ov()/check()/URI_PREFIX and config.yaml keywords/dedup/incremental for Git keyword recall, structured drafts, ov semantic dedup, and deterministic writes; on 2026-12-10 the user selected three extension categories while decision paths/keys remained unchanged.
- Flags: --check (config/keyword self-check without writing), --selftest (pure-function tests), --only (repo or group/name), --dry-run (print would-be writes without executing), --wait (CLI help says execute writes, but internal ov write omits --wait and relies on verify_written), --limit (int, default MAX_PER_REPO=20), --cat (bug_fix/bug_root_cause/config/deploy_env/decision, default all); invalid --cat exits 2; examples `--only <repo> --wait` and `--wait --limit 20`.

## Validation And Writeback
- --check asserts EN/ZH non-empty before discovery, reports repository/keyword/skip/cats/issuerx counts, first five names, and classification list, then prints `check OK: repos=... keywords en=... zh=... skip=... cats=... issuerx=...`; main() parses categories, returns early for selftest/check, passes cats_filter/pending_uris, runs verify_written after writes unless dry-run, loads state, discovers/processes repos, prints written/skipped counts and summary, and exits 1 after stderr if no repos found.
- --selftest runs recall, dedup, desensitization tests; success reports six original checks: recall, skipping, dedup normalization, frontmatter, masking, and dedup echo filtering.
- The 2026-12-10 v3 selftest also covers category recall, Zentao IDs, cross-category isolation, unchanged decision keys, category fields/state, rename, whitelist, dual-path category filtering (cats_filter=["decision"] and cats_filter=["bug_fix"] each capture one write with pending URIs; default all writes two; decision dry-run snapshots include URI_PREFIX but not changed_files), pending URIs, timeout, and readback.
- _write_with_retry submits `ov write --from-file` without `--wait` to avoid false semantic-processing timeouts; TimeoutExpired returns False with `[pending] uri=... write timeout -> defer to readback` rather than raising, transient RuntimeErrors retry, final/non-transient errors raise; a selftest injects TimeoutExpired from ov and asserts `_write_with_retry("u", "/tmp/x") is False`.
- verify_written reads URIs in batches of 20, retries 3 times with 2-second delays, treats output without NOT_FOUND/not found as success, collects failed URIs, prints `[verify-failed]` per URI and `[verify-summary] failed=<n> / total=<n>`, returns failed list; selftests confirm flaky reads can succeed after retries and constant failure returns all URIs; _write_commit writes markdown to a UTF-8 temporary .md in system tmp with delete=False, calls _write_with_retry, and unlinks it in finally.

## Classification And Dedup
- CAT_RULES is built from bug_fix, bug_root_cause, config, and deploy_env plus decision separately; each has uri_prefix, signals, skip_patterns, and limit from config.yaml; skip pattern `^chore\(version\)` prevents version-bump commits from being classified as config.
- classify_categories allows multiple categories per commit and excludes decision; extract_issue_ids returns sorted numeric Zentao bug/task IDs from `bug #NNN`, Zentao view URLs, and Chinese task/requirement/bug references.
- dedup_key(subject, body) uses subject plus body[:200], lowercases, replaces punctuation/non-CJK with spaces, drops stop words the/a/of/and/to/in/for/改为/决定 and one-character words, then hashes sorted unique words with sha1(...).hexdigest()[:16]; its docstring calls this topic+conclusion semantic normalization from review revision P1.
- Cross-category dedup prefixes keys by category, so identical text yields different bug_fix/config keys; `0 results` and `Ranked by relevance` CLI echoes are not hits; `_dedup_hit` drops lines starting with `cmd:` because that echo always contains `dedup_key`, and only result-body `dedup_key:` lines count; `_ov_search_dup` runs `ov search dedup_key:{ck} --limit 3` and returns False on exception so dedup failures do not block writes.
- Only bug_root_cause calls `_changed_files(path, sha)`; it runs `_git(cwd, "show", "--stat", "--format=", sha)`, lists at most 12 changed files with renames taking the new path, reconstructs directory prefixes for `{old => new}`, parses pipe-separated stat rows, warns and returns empty on Git failure or no files, and comma-joins the result.

## Format State And History
- make_memory builds did from sanitized repo plus sha[:8]; without a category it keeps the original 5-field decision format and did `r-aaaaaaaa` without `memory_type`/`source_issue`; with a category it appends `-bug_fix`, adds `memory_type: bug_fix`, adds `source_issue: 40438` when supplied, and adds `changed_files` when supplied; decision paths do not pass memory_type.
- `check()` rejects plaintext sensitive values such as passwords; secrets must use `ov_privacy` references.
- State keys are `done_sha`, `decisions`, `category_done`, and `category_keys`; decision keys are unchanged and category state uses independent keys so idempotency is not polluted; `category_done` entries are `f"{sha}:{cat}"` so each SHA is written once per category.
- `process_repo` reads up to 200 commits per repo, skips SHAs in extract_state.json, accepts cats_filter=None/pending_uris=None, records done_sha and dedup keys, saves state only when not dry-run, submits writes without `--wait` for later readback, and parse_cat_filter validates CAT_RULES plus decision with ValueError on illegal values.
- 于 2026-12-10 category wiring was completed, verified, committed as `c93b060cf`, and pushed to origin/main; `--cat config --dry-run` was skipped because LiteLLM/Ollama embedding was unavailable, and offline selftest dual-path assertions covered filtering.


<!-- MEMORY_FIELDS
{
  "category": "scripts",
  "name": "extract_decisions_py",
  "source_extraction_id": "f07c092b6ee747baad80b56c8652f323",
  "peer_id": "github.com-tyvt-skills",
  "source_extraction_ids": [
    "6be1a7642a2d4ae18b62a6e0154b117c",
    "fbbba6cacc1e435e81bf7a2d040898cd"
  ],
  "version": 12,
  "memory_type": "entities"
}
-->