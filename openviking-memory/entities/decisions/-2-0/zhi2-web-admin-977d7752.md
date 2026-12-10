---
decision_id: -2-0/zhi2-web-admin-977d7752
source_repo: 产品2.0/zhi2-web-admin
commit_sha: 977d7752ff064cc340c910c174a1408be48de1b0
created: 2026-01-29
dedup_key: aebaa9718c5885dd
---

# refactor(物业维护): 移除表格列中的链接类型及点击函数



将物业管理区域名称和报修编号列的type属性从'link'改为普通文本，并移除对应的点击处理函数。
同时为选择对话框添加setData事件处理，统一数据设置方式。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->