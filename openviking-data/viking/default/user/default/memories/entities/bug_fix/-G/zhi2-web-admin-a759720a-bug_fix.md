---
decision_id: -G/zhi2-web-admin-a759720a-bug_fix
source_repo: 榆林G/zhi2-web-admin
commit_sha: a759720a2640a031b058e1c510290045e165f418
created: 2026-11-13
dedup_key: bug_fix:ffd6a34340730604
memory_type: bug_fix
---

# fix(operlog): 优化关联单据id展示及跳转逻辑



- 添加导入导出操作不关联单据id的判断，避免显示假id
- 修改关联单据id展示逻辑，导入导出及无值统一显示为 '-'
- 调整单据id可跳转链接条件，仅真实单据主键渲染链接
- 更新跳转业务数据详情页的权限判断，使用统一方法判断是否可跳转
- 代码注释补充导入导出操作特殊处理说明

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->