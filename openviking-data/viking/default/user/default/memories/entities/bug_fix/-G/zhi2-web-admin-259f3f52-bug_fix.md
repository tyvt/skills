---
decision_id: -G/zhi2-web-admin-259f3f52-bug_fix
source_repo: 惠山二期G/zhi2-web-admin
commit_sha: 259f3f52a6ee849e8131110a47ed3c11070b09a9
created: 2025-12-03
dedup_key: bug_fix:33095c61960951a0
memory_type: bug_fix
---

# fix(property): 修复中标公司记录ID获取逻辑错误



当refType为2时，使用winBidderCompanyRecordId获取公司信息，避免错误使用tenderPlan.companyId

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->