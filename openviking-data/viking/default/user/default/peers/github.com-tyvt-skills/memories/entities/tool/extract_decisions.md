# 摘要
# extract_decisions
A pure Python Phase2 script that extracts decision and category memories from git commits and writes them through the ov CLI.

## Description
- Located at D:\repository\skills\scripts\memory-pipeline\extract_decisions.py.
- Reads git commit messages and changed files, then emits frontmatter memory markdown for the ov CLI.
- CLI flags are --check, --selftest, --only, --dry-run, --wait, and --limit (default MAX_PER_REPO).

## Classification
- Supports categories bug_fix, bug_root_cause, config, and deploy_env, each with uri_prefix, signals, skip_patterns, and limit.
- config uses skip_patterns '^chore\(version\)' so version-bump commits are not classified as config.
- Extracts issue IDs from 'bug #NNN', Zentao bug/task/story view URLs, and Chinese Zentao task/requirement/bug references, returning sorted numeric IDs.
- Cross-category dedup isolation prefixes dedup keys with the category, so the same commit text yields different keys for bug_fix and config.
- A CLI echo line such as '0 results' or 'Ranked by relevance' is not a dedup hit; only a result-body dedup_key: line counts.

## Memory format and state
- Without a category, make_memory keeps the original 5-field decision format and did 'r-aaaaaaaa', with no memory_type or source_issue fields.
- With a category, did gains a '-bug_fix' style suffix and frontmatter gains 'memory_type: bug_fix' and 'source_issue: 40438'.
- check() rejects plaintext sensitive values such as passwords; secrets must use ov_privacy references.
- State keys are done_sha, decisions, category_done, and category_keys.



（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->