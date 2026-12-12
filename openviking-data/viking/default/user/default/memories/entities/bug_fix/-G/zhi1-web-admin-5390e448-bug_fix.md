---
decision_id: -G/zhi1-web-admin-5390e448-bug_fix
source_repo: 太仓G/zhi1-web-admin
commit_sha: 5390e4482a7e07216a1c428160a12af692b42a23
created: 2026-08-14
dedup_key: bug_fix:020176e80f3d8129
memory_type: bug_fix
---

# fix(detail.vue): remove redundant assignment of decisionId in maintainDecision component



Eliminated the unnecessary assignment of `this.form.decisionId` to `undefined` during the form reset process, streamlining the state management in the maintainDecision detail view.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->