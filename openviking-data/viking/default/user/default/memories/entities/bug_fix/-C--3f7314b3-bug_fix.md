---
decision_id: -C--3f7314b3-bug_fix
source_repo: 苏住房防汛C端
commit_sha: 3f7314b39d4da833a718a0e36f1f1e023b1e7136
created: 2026-11-17
dedup_key: bug_fix:96033fb52f066036
memory_type: bug_fix
source_issue: 6682
---

# fix(数智): 按账号权限过滤区域数据(bug 6682)



- 统计接口(getKeyData/getBenefitData/getRepairData/getSunshineOverview)透传 parentDeptId
- 区域 chips 改由 /system/dept/treeInPermission 权限树生成，区级及以下账号无全市项
- 无有效权限区域时不发统计请求，避免空参=全市越权；chip 切换带 deptId 重新请求
- 补 e2e：无全市项/parentDeptId 透传/切换刷新/空树零请求

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->