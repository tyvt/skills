---
decision_id: -G-1ac78f0a-config
source_repo: 苏住房G
commit_sha: 1ac78f0a1fc22e0a59a35f17f92f7b1b70ff21cb
created: 2026-10-26
dedup_key: config:d84bafe5ca603e39
memory_type: config
---

# chore: enhance ci-doctor script to support bun package manager



- Added detection for bun in the detectPM function by checking the build.sh file.
- Updated LOCK_BY_PM to include bun.lock for bun package manager.
- Modified console output to include bun installation command.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->