---
decision_id: -/zhi2-web-admin-029552b4-bug_fix
source_repo: 宜兴公共收益/zhi2-web-admin
commit_sha: 029552b4ef182ebe2fa2e652c053b7c41d13e32c
created: 2026-04-28
dedup_key: bug_fix:cf42dd3938228e37
memory_type: bug_fix
---

# fix: 修复公共头部与附件 busId 异常



修复 HeadTitle 公共组件布局异常，重构头部信息栏渲染
修复 HeadTitle 标签文案格式化异常问题
新增态下跳过附件包查询，避免 /file/appendix/listAppendixPackage 传入 busId=add
保持全局 getId 逻辑不变，将影响范围收敛到附件相关组件

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->