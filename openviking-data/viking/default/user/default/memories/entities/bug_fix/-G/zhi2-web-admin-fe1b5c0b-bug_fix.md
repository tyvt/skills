---
decision_id: -G/zhi2-web-admin-fe1b5c0b-bug_fix
source_repo: 惠山二期G/zhi2-web-admin
commit_sha: fe1b5c0b058ea0207855c230b1bfdfca19075ebf
created: 2025-12-10
dedup_key: bug_fix:a366bf7b14721301
memory_type: bug_fix
---

# fix: 修复菜单表单提交时parentId未设置默认值的问题并调整弹窗默认高度



修改菜单表单提交逻辑，当parentId为空时默认设置为0，避免后端处理异常
同时将zs-dialog组件的默认高度从'auto'调整为'90%'以改善用户体验

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->