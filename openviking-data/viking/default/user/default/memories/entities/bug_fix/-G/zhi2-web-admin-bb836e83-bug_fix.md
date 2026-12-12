---
decision_id: -G/zhi2-web-admin-bb836e83-bug_fix
source_repo: 苏住房G/zhi2-web-admin
commit_sha: bb836e838b8ee4192b3a9941765b325a90cea2dc
created: 2026-08-12
dedup_key: bug_fix:789e8f997501f79a
memory_type: bug_fix
---

# refactor(delete): 统一删除弹窗提示与删除逻辑



1.  为所有删除确认弹窗添加自定义提示文案"请确认是否删除"
2.  重构多页面删除逻辑，支持区分银行数据和业务数据并调用对应删除接口
3.  新增删除前空数据校验，优化批量删除按钮禁用逻辑
4.  添加表格引用修复选中项清空问题

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->