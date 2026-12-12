---
decision_id: -V2/zhi2-web-admin-92428097-config
source_repo: 无锡锡山V2/zhi2-web-admin
commit_sha: 9242809762abe4ec17d2d84822eef6637ff161aa
created: 2026-06-26
dedup_key: config:291b6adc68f8428b
memory_type: config
---

# Enhance login functionality with multiple login methods



- Added support for different login methods: username/password, phone number/sms code, and a combination of both.
- Introduced a new state property `loginMethod` to manage the selected login method.
- Updated the login form to dynamically render fields based on the selected login method.
- Implemented validation for the login method in the platform configuration.
- Enhanced the platform configuration detail view to allow selection of the login method.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->