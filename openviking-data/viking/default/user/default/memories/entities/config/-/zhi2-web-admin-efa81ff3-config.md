---
decision_id: -/zhi2-web-admin-efa81ff3-config
source_repo: 门户/zhi2-web-admin
commit_sha: efa81ff3e99fce43d616574cb85ef93393201517
created: 2026-10-15
dedup_key: config:36038eb29d5897c3
memory_type: config
---

# feat(login): implement registration type selection dialog and update registration flow



- Added a new `RegisterTypeDialog` component for selecting registration types.
- Updated the login view to include a conditional link for institution registration, which opens the new dialog.
- Introduced a method to handle registration page redirection based on selected type, utilizing a configurable registration URL.
- Enhanced platform configuration to allow setting a registration URL for dynamic routing.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->