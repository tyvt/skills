---
decision_id: -G/zhi2-web-admin-bef0c34e-bug_fix
source_repo: 苏住房G/zhi2-web-admin
commit_sha: bef0c34eb604f18090bb5c1f3f44f262c1adf94b
created: 2026-11-13
dedup_key: bug_fix:9a222dd33870c059
memory_type: bug_fix
source_issue: 5819
---

# fix(home-v2): 物业服务企业总数量跳转不再按区域过滤 (zentao#6576)



第一轮修复后筛选框已为空，但列表仍全是本地企业：非本地企业不挂在市级区域树下，portalQueryParams() 在全市状态仍返回 parentDeptId，被后端按区域过滤掉。

company 总数项增加 excludeRegionParam:true（复用 bug#5819 已有机制），跳转不携带 parentDeptId。companyLocal 保留区域条件，companyNonLocal 原本已排除。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->