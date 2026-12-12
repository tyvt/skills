---
decision_id: -/zhi2-web-admin-8d8f938c-config
source_repo: 宜兴公共收益/zhi2-web-admin
commit_sha: 8d8f938c096323d2d88927849ccf4cb678fbbb9f
created: 2025-12-17
dedup_key: config:0b6af79c4f8cc0c3
memory_type: config
---

# feat(表格组件): 优化表格行高配置并移除滚动行数限制



- 在 HotTable 组件中添加 rowHeight 属性以自定义行高
- 移除 zs-table 组件中 rowNumScroll 相关逻辑，简化表格高度控制
- 删除首页中已注释的无数据空状态显示代码

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->