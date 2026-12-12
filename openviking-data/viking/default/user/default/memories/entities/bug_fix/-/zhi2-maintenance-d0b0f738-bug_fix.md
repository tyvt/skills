---
decision_id: -/zhi2-maintenance-d0b0f738-bug_fix
source_repo: 苏住房后端/zhi2-maintenance
commit_sha: d0b0f73890c4cdde74924b080efd66d7e417df1f
created: 2026-02-05
dedup_key: bug_fix:5bbaacd014d0e3cd
memory_type: bug_fix
---

# refactor(fundWithdraw): 优化支取清册生成逻辑并修复预览模式数据处理



- 调整资金支取申请保存时机，确保预览模式下不修改数据库数据
- 完善分摊清册生成算法，按shareScope维度精确控制金额分配
- 引入上下界约束分摊机制，确保各类型金额不超过剩余额度
- 添加详细的代码注释说明分摊口径和关键不变量约束
- 集成NumberUtil工具类处理非负数值标准化操作
- 优化分配算法实现带上限和带上下界的金额分配功能

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->