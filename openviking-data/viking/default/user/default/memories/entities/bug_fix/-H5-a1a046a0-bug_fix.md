---
decision_id: -H5-a1a046a0-bug_fix
source_repo: 门户H5
commit_sha: a1a046a0491a2470685de4b5aa663d4dc672c408
created: 2026-11-12
dedup_key: bug_fix:a3cae11b5b18bfe2
memory_type: bug_fix
---

# fix: drop dead references to never-committed tools/testing



test script now only runs uni build -m test (repo has no test assets); remove test:watch/test:e2e/workspaces and tsconfig.tests.json from typecheck. Fixes CI ENOENT on tools/testing/package.json.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->