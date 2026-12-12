---
decision_id: -/zhi2-web-admin-f98ac7da-bug_fix
source_repo: 门户/zhi2-web-admin
commit_sha: f98ac7da74684a313bb12183b6b4c40da152fe77
created: 2026-10-23
dedup_key: bug_fix:4400c36abcd0e70b
memory_type: bug_fix
---

# fix(unified-login): 提前平台 banner 文字动效开始时间



原 2.35s 延迟导致滚动到 banner 时要等一会儿才动，提前到 1.6s；
徽标淡入相应从 3.6s 调整为 2.5s，保持与文字的错峰节奏。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->