---
decision_id: -H5-d87d8636-config
source_repo: 太仓一网通办H5
commit_sha: d87d863653796ea1d27f1b6e02a19cb13b7f26d6
created: 2026-07-30
dedup_key: config:8e6832c884ff181f
memory_type: config
---

# Enhance ResultStatisticsTab component to support maintain result options



- Added a new reactive reference for maintain result options to manage different decision types.
- Updated the computed property for result type name to dynamically select between result options based on the decision type.
- Integrated fetching of maintain result options during component mount for improved data handling.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->