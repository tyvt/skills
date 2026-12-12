---
decision_id: -/zhi2-web-admin-a09f8b0a-config
source_repo: 门户/zhi2-web-admin
commit_sha: a09f8b0a987bb7fdd91b90b53495d153467e145b
created: 2026-07-28
dedup_key: config:f37665e018fcb91c
memory_type: config
---

# Enhance portal API rewrite and update department view



- Added a new mapping for the department list API endpoint in the portal API rewrite utility.
- Updated the department view to ensure the API call includes a leading slash for correct endpoint resolution.
- Removed unused login type options from the login information view, simplifying the component and improving performance.

These changes improve API endpoint management and streamline the user interface for better usability.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->