---
decision_id: -2-0/zhi2-web-admin-c07d298e-config
source_repo: 产品2.0/zhi2-web-admin
commit_sha: c07d298e1920d010217d1a7b9b9b872cdb7cc433
created: 2026-08-11
dedup_key: config:c07d58ddb07bc793
memory_type: config
---

# feat(platformConfig): add webpage title configuration feature



1. add webTitle field to platform config state
2. add webpage title input form and validation in config page
3. add watcher in App.vue to dynamically update document title
4. set default document title from config in app init action

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->