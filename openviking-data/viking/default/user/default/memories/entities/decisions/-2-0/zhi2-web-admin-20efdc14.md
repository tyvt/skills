---
decision_id: -2-0/zhi2-web-admin-20efdc14
source_repo: 产品2.0/zhi2-web-admin
commit_sha: 20efdc148fbea5dbbb50c563af6e25882e2251ad
created: 2026-01-16
dedup_key: 797cfe872bef723c
---

# feat(维修模块): 添加删除类型配置并更新弹窗标题



- 在维修模块的多个组件中添加deleteType配置以支持不同的删除方式
- 将repairDtlDialog弹窗标题从"弹窗名称"改为更具体的"踏勘明细"
- table混入中根据deleteType实现不同的删除请求逻辑

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->