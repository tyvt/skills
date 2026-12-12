---
decision_id: -C/zhi2-mobile-shimin-93a430bd-bug_fix
source_repo: 苏住房C/zhi2-mobile-shimin
commit_sha: 93a430bda03ffffa8eb9765ff4cd1ba76a658cd7
created: 2026-07-15
dedup_key: bug_fix:29daf175f002d6c1
memory_type: bug_fix
---

# fix: Improve error handling in HTTP client



- Updated error handling logic in createHttpClient to ensure that error messages are only shown when not in noReject mode.
- Enhanced user feedback for request timeouts by maintaining existing toast notifications while refining the conditions under which they are displayed.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->