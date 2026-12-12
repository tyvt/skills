---
decision_id: -/zhi2-web-admin-a54bb776-bug_fix
source_repo: 淮安物管/zhi2-web-admin
commit_sha: a54bb776975ded6338c7cd398b311cfabc9b0209
created: 2026-01-29
dedup_key: bug_fix:859d192d67f29f0c
memory_type: bug_fix
---

# refactor(views): 移除未使用的组件和重构选择对话框逻辑



移除多个未使用的视图组件，包括 homeland 和 property 模块下的多个文件。重构多处选择对话框逻辑，使用统一的 SelectDialog 组件替代原有的 zs-select-dialog 实现，提升代码复用性和可维护性。同时调整表格列的对齐方式和格式化函数，优化界面显示效果。

修复多处选择对话框的显示逻辑，确保在关闭对话框时正确重置表单状态。移除冗余的对话框模板代码，简化组件结构。调整部分表格列的右对齐显示，优化数字类型数据的展示效果。

更新多处表单字段的格式化函数，确保街道和社区信息的正确显示。移除未使用的 complexDialog 相关代码，简化 complexChange 组件的逻辑。优化多处组件的导入和导出逻辑，提升代码整洁度。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->