---
decision_id: -V3/zhi2-web-admin-ffb33b5a-bug_fix
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: ffb33b5a033d51b43ceb20a48916f017afde44ba
created: 2026-09-22
dedup_key: bug_fix:d35beeda1a9b982b
memory_type: bug_fix
---

# fix: scope two-segment list route hint to additional/correction only



The previous change applied the two-segment pathHint to every list
route, which could skip hint matching for detail routes whose path
does not share the same two-segment prefix. Restrict it to the menus
that actually need it (缴款通知书补录/冲正 share one filePath pair).

Generated with [Devin](https://cli.devin.ai/docs)

Co-Authored-By: Devin <158243242+devin-ai-integration[bot]@users.noreply.github.com>

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->