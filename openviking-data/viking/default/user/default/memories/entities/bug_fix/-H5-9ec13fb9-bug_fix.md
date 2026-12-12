---
decision_id: -H5-9ec13fb9-bug_fix
source_repo: 园区表决H5
commit_sha: 9ec13fb9cea0ceef74dfdd99e42afc4eb40a1d84
created: 2026-01-23
dedup_key: bug_fix:3ba74d79eb63d9e1
memory_type: bug_fix
---

# fix(ResultDetail): 仅在未提供alfrescoFileUuid时设置img值



避免当route.query.alfrescoFileUuid存在时覆盖img值

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->