---
decision_id: -G/zhi2-web-admin-dad5d73b-config
source_repo: 无锡市区G/zhi2-web-admin
commit_sha: dad5d73b882162e6d7a57684c636e097fcaa183c
created: 2026-06-10
dedup_key: config:821ed332ac4ddcc4
memory_type: config
---

# Add organRegisterStatus to app state and update login and platform config views



- Introduced organRegisterStatus in app state with a default value.
- Updated enableRegister method in login.vue to check organRegisterStatus for registration eligibility.
- Added form item for organRegisterStatus in detail.vue with radio options for enabling/disabling organization registration.
- Enhanced detailCallback to set organRegisterStatus based on response data.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->