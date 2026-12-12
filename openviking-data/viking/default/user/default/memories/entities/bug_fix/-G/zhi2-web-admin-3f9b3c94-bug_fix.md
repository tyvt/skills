---
decision_id: -G/zhi2-web-admin-3f9b3c94-bug_fix
source_repo: 苏住房G/zhi2-web-admin
commit_sha: 3f9b3c94ae7c4ed0e78aecd691b44c9195463f8e
created: 2026-07-28
dedup_key: bug_fix:456a645d5631c079
memory_type: bug_fix
---

# feat(complex): update API method and add dynamic API suffix



- Changed the API method to 'post' for data retrieval in the complex view.
- Introduced a computed property `apiSuffix` to dynamically set the API endpoint suffix.
- Updated API calls to utilize the new method and suffix, enhancing flexibility in data requests.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->