---
decision_id: -2-0/zhi2-web-admin-d5fb656d
source_repo: 产品2.0/zhi2-web-admin
commit_sha: d5fb656d1fe472adfd8e504ca005c8f85cf92d71
created: 2026-01-23
dedup_key: 36dfc95b57bd4a43
---

# refactor(property): 将标签类型字段改为文本类型并优化表单处理逻辑

决策背景：命中决策信号 改为。

修改多个视图中的字段类型从'tag'改为'text'，移除不必要的表单内容检查
优化党组织详情页的代码结构，将选项计算属性移到更合理的位置

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->