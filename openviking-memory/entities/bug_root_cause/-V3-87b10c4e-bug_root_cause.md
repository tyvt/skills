---
decision_id: -V3-87b10c4e-bug_root_cause
source_repo: 苏州市房地产监测V3
commit_sha: 87b10c4e6bbf13d8797196070683c8613f74a35b
created: 2026-11-27
dedup_key: bug_root_cause:3e55954a4bc6770d
memory_type: bug_root_cause
changed_files: docs/frontend/common-errors.md
---

# 补充业务对账选归集账号假分页错误台账



记录 selectAccountList 因 Page 未传入 Mapper 导致物理分页未生效的根因、修复方式与同类风险，便于后续弹窗分页问题排查。

Generated with [Devin](https://devin.ai)

Co-Authored-By: Devin <158243242+devin-ai-integration[bot]@users.noreply.github.com>

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->