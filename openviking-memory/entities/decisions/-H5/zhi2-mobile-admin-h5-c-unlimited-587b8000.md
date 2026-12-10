---
decision_id: -H5/zhi2-mobile-admin-h5-c-unlimited-587b8000
source_repo: 无锡市区小程序嵌入H5/zhi2-mobile-admin-h5-c-unlimited
commit_sha: 587b8000a99b90a9c5f37f580b7c388f2a43d94b
created: 2026-10-23
dedup_key: 89ea2d081cbcc349
---

# feat(portal): 业主决策确认弹窗增加适用范围红字提示



- 新增 owner-decision-confirm-modal 自定义弹窗（红字加粗适用范围 + 原核验说明）
- usePortal 由 uni.showModal 改为 portalStore 控制弹窗
- 首页与我的页挂载弹窗组件

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->