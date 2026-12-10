---
decision_id: -2-0/zhi2-web-admin-41be6129
source_repo: 产品2.0/zhi2-web-admin
commit_sha: 41be6129c72ae8c6fb43299b33a1395f2f00f82d
created: 2026-02-09
dedup_key: fa194e96cb0ac887
---

# refactor(审批记录): 优化审批记录表格列显示和分页参数



- 将项目节点名称字段从mainNodeName改为menuName
- 操作列使用字典格式化显示commentType
- 处理意见列直接显示comment字段
- 修改默认分页大小为10
- 调整API调用参数结构

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->