---
decision_id: -2-0/zhi2-web-admin-3382ba01-config
source_repo: 园区物管2.0/zhi2-web-admin
commit_sha: 3382ba019067fe863789c158f04c81d6cda8d941
created: 2025-12-31
dedup_key: config:074f5d47c1716d28
memory_type: config
---

# feat: 为表格列添加面积格式化器



为多个视图中的表格列添加了面积格式化器，用于统一显示面积数值的格式。这些修改主要涉及物业管理、维修资金、房屋信息等模块的表格显示。

修改内容包括：
- 为面积相关的列添加 formatter 属性
- 统一使用 this.formatters.areaFormatter 进行格式化
- 涉及多个视图文件的表格列配置调整

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->