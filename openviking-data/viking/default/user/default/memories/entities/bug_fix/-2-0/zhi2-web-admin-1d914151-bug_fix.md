---
decision_id: -2-0/zhi2-web-admin-1d914151-bug_fix
source_repo: 园区物管2.0/zhi2-web-admin
commit_sha: 1d9141519ebb09d092825e02c2ef3a2550ef1c67
created: 2026-10-26
dedup_key: bug_fix:cef75f63b7ea3178
memory_type: bug_fix
---

# fix: 楼幢授权弹框增加选择维度（项目/宗地）



待选楼幢查询支持在搜索区切换 buildingSourceType（1 项目 / 2 宗地），切换后重新请求 pageOptionalProjectBuilding。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->