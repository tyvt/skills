---
decision_id: -2-0/zhi2-web-admin-7ed17cd9
source_repo: 产品2.0/zhi2-web-admin
commit_sha: 7ed17cd9594f2406998bde9188c5a4160269388a
created: 2026-01-27
dedup_key: 9fb8aef545777817
---

# fix(维修模块): 修复表格列宽及状态显示问题，优化错误处理和路由跳转



- 调整维修申请编号列宽从180px到200px
- 修复物业管理区域ID不存在时的错误提示
- 将业务状态显示从dict改为tag类型
- 优化表格选择列的条件判断
- 添加维修方案和维修申请的详情页跳转功能
- 修复表格合计计算使用错误字段的问题，改用精确计算工具

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->