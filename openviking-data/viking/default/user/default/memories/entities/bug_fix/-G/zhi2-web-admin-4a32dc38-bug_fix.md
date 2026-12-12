---
decision_id: -G/zhi2-web-admin-4a32dc38-bug_fix
source_repo: 苏住房G/zhi2-web-admin
commit_sha: 4a32dc38f01b4bb8e9283195b513c74c2c7912a7
created: 2026-11-13
dedup_key: bug_fix:34997b4476f0f976
memory_type: bug_fix
source_issue: 6559
---

# fix(benefit): bug 6559 资金拨付详情查看态补充「本次支取合同金额」并保留合同维度金额



同名缺陷：查看态 contentInfo 合同分支漏 push noticeAmount；getDetail 未对合同维度金额兜底。与惠山二期G 同步修复。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->