---
decision_id: -/zhi2-web-admin-611ea96d-config
source_repo: 淮安物管/zhi2-web-admin
commit_sha: 611ea96d25e17435f5cc0f0f006a13d7472bd18d
created: 2026-01-27
dedup_key: config:4a3465475391a985
memory_type: config
---

# fix(companyReport): 移除verifiedScore字段仅保留verifiedContext



当index小于2时，仅保留verifiedContext字段以简化数据结构

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->