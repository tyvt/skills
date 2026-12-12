---
decision_id: -G/zhi2-web-admin-4defa212-bug_fix
source_repo: 苏住房G/zhi2-web-admin
commit_sha: 4defa2128acc0236c969072eaef7471459f79061
created: 2026-08-12
dedup_key: bug_fix:3acf703a484d0a9b
memory_type: bug_fix
---

# fix(zs-dialog): 修复弹窗高度计算和内部滚动容器异常问题



1. 调整弹窗默认flex布局和内部滚动行为
2. 新增弹窗高度自适应计算逻辑，限制最大高度为窗口92%
3. 新增重置和中和内部滚动容器的工具方法
4. 修复弹窗body区域滚动样式异常问题

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->