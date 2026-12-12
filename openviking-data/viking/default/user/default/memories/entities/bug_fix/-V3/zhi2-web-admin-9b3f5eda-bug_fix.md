---
decision_id: -V3/zhi2-web-admin-9b3f5eda-bug_fix
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 9b3f5eda9d899830db810059e2e69de2d9cd0a36
created: 2026-10-30
dedup_key: bug_fix:1d74d80cc452caa3
memory_type: bug_fix
---

# fix(company): 营业期限结束日为空时显示长期



企业基本信息只读区、备案详情、变更对比和楼盘表项目信息统一用 formatBusinessTerm：结束日期为空表示长期，不再拼成至 -。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->