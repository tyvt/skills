---
decision_id: -2-0/zhi2-web-admin-0c6fe1a2-bug_fix
source_repo: 产品2.0/zhi2-web-admin
commit_sha: 0c6fe1a20b22eb933b78923750fa8ee865b9a936
created: 2026-01-16
dedup_key: bug_fix:7ec679f15242ab99
memory_type: bug_fix
---

# refactor: 重构组件结构，提取公共组件到共享目录



feat: 新增ChartDialog组件用于展示账户图表
feat: 新增DepositTypeDialog组件用于选择缴存方式
feat: 新增BuildingTable组件作为楼栋表格基础组件
feat: 新增AgreementDetailsTable组件用于协议明细展示
feat: 新增ScopeSelectDialog组件作为范围选择基础组件

fix: 修复多处组件引用路径问题
fix: 调整jscpd检测阈值配置

style: 统一多个组件的样式和结构
style: 优化代码格式和注释

chore: 移除重复代码，优化组件复用

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->