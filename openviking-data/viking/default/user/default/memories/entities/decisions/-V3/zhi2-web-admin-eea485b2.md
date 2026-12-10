---
decision_id: -V3/zhi2-web-admin-eea485b2
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: eea485b247c408616eacf63a879c6ffc68d44778
created: 2026-10-29
dedup_key: 6bb1d862f57c1458
---

# feat(buildingChange): 楼盘表改为跳转独立楼盘表页，移除本地弹窗

决策背景：命中决策信号 改为。

楼幢变更记录详情（projectManagement/buildinginfo/changeDetail.vue 与 building/buildingChange/detail.vue）的楼盘表按钮不再打开 zs-select-dialog 本地弹窗，改为与项目详情一致：按文件路径解析路由后跳转 projectManagement/buildingTable，并透传 id/projectId 供独立页 resolveProjectId 使用。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->