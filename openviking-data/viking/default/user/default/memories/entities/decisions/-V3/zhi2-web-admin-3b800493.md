# zhi2-web-admin-3b800493（实体记录）

---
decision_id: -V3/zhi2-web-admin-3b800493
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 3b800493e0cb69ad3184107ef0f5da142fe69ea0
created: 2026-09-22
dedup_key: 07878b20d189746d
---


# zhi2-web-admin-3b800493

技术记忆（zhi2-web-admin-3b800493）。

# fix: correct API calls in capital and supervision detail pages



- planChange: load original fund plan on add mode instead of querying
  change detail with fundPlanId
- riskregister/detail: route riskrelieve to its own endpoints with
  riskProRelieveId as primary key
- usemoneyRevoke/noticeChange: use /repeal suffix and keep existing id
  for post-save navigation
- ShareholderTable: replace legacy /company/gdxx/list with
  /company/shareholder/pageNoPermissions and new VO field names
- deposit/additional: navigate by noticeAdditionalId
- ruoyi: resolve list route hint for two-segment paths

Generated with [Devin](https://cli.devin.ai/docs)

Co-Authored-By: Devin <158243242+devin-ai-integration[bot]@users.noreply.github.com>


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->