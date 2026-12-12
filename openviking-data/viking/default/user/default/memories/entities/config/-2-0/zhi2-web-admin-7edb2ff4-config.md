---
decision_id: -2-0/zhi2-web-admin-7edb2ff4-config
source_repo: 产品2.0/zhi2-web-admin
commit_sha: 7edb2ff40427bd4a77c6058d9aa10b0f35d845c9
created: 2026-01-23
dedup_key: config:bf98c3c460de247c
memory_type: config
---

# feat(dict-tag): 支持数组类型的value值



refactor(detail-template): 重构详情模板组件，优化标签显示和布局计算
- 使用dict-tag组件显示标签类型数据
- 优化值单元格的colspan计算逻辑
- 添加金额类型显示支持

style: 格式化多个vue文件代码，统一缩进和属性换行
- 调整属性换行和缩进风格
- 统一组件闭合标签格式
- 优化模板结构可读性

chore: 更新项目依赖和eslint配置
- 添加vuedraggable依赖
- 更新babel相关依赖
- 调整eslint规则配置
- 删除无用entry.js文件

refactor: 重构多个详情页面的表单布局和数据展示
- 统一使用DetailTemplate组件
- 优化表单字段布局
- 改进标签类型数据显示
- 调整表单验证规则结构

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->