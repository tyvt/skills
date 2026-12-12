---
decision_id: -G/zhi2-web-admin-bdc0d3ea-bug_fix
source_repo: 苏住房G/zhi2-web-admin
commit_sha: bdc0d3ea7d40cbc0622e6430fafd3e539862e8b0
created: 2026-10-29
dedup_key: bug_fix:5c789f73513fbec7
memory_type: bug_fix
source_issue: 5874
---

# Merge branch 'feat/task-2095-workorder-migration' into develop/v2.6.2-suzhufang



补齐 task 2095 工单迁移遗漏：延期弹窗、转交弹窗（含转交单打印）、
工单预警页面与 public/assets/images/alert 图标、工单分类计时方式/诉求对象字段。

冲突解决：order/detail.vue actionButtons 采用迁移分支 pushButton 统一
checkPermission 收口（含 bug 5874 转办/催办/退单校验），移除重复
hasPermission 局部校验。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->