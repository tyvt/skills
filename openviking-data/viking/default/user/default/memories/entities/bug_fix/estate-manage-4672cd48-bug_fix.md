---
decision_id: estate-manage-4672cd48-bug_fix
source_repo: estate-manage
commit_sha: 4672cd48504ae32bd605e8cae1d79715e40f0f56
created: 2025-12-29
dedup_key: bug_fix:ddd99c82c3397cd6
memory_type: bug_fix
---

# fix(config): 修复配置属性默认值设置



- 为piDeptId配置添加默认空值处理
- 为pmDeptId配置添加默认空值处理
- 为deDeptId配置添加默认空值处理
- 避免配置缺失时的属性绑定异常

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->