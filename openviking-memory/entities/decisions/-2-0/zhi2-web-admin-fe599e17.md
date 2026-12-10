---
decision_id: -2-0/zhi2-web-admin-fe599e17
source_repo: 产品2.0/zhi2-web-admin
commit_sha: fe599e17417640117807a0e82f50427c9e0519e3
created: 2025-12-17
dedup_key: f457560976b0b125
---

# refactor(OperationBtnGroup): 重构操作按钮组组件及清理无用代码



- 重构操作按钮组组件，将更多按钮拆分为附件、流程查看和制单信息三个独立按钮
- 移除不再使用的showPrint2和showMore属性及相关代码
- 清理多个视图文件中已注释或无用的代码
- 调整附件抽屉组件，将created钩子改为open事件处理
- 优化按钮样式，移除不必要的边距

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->