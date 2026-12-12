---
decision_id: --e29f9274-bug_fix
source_repo: 昆山市民
commit_sha: e29f9274943fdf9486c22b6c79aa71ecac02edc5
created: 2026-08-03
dedup_key: bug_fix:a659bbd48eb65458
memory_type: bug_fix
---

# fix: skip optional deps during CI install to avoid canvas hang



pdfjs-dist pulls optional canvas which can hang node-gyp on the runner and exceed the 1h job timeout.

Co-authored-by: Cursor <cursoragent@cursor.com>

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->