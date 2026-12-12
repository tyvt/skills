---
decision_id: -G/zhi2-web-admin-dc5137eb-config
source_repo: 惠山二期G/zhi2-web-admin
commit_sha: dc5137ebd858204e5e09aeca9536f6afbeab3553
created: 2026-10-10
dedup_key: config:9e9b43952ef72fb0
memory_type: config
---

# Enhance voting item dialogs and tables with new fields and validation



- Updated DecisionDetailDialog.vue to dynamically set decision type based on form values.
- Added '是否必填' and '是否支持弃权' fields to VotingItemsDialog.vue, including validation rules and default values.
- Enhanced VotingItemsTable.vue to display '是否必填' and '是否支持弃权' columns with appropriate labels.
- Implemented logic in VoteRangeDialog.vue to manage the display of the abandon option based on selection type.
- Introduced methods for handling selection changes and validation in CandidateConfigTable.vue to support new requirements.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->