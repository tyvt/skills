---
decision_id: -G-d0305fdb
source_repo: 昆山G
commit_sha: d0305fdb6b4bc1582fc46f5453dedd417e1384e0
created: 2026-10-28
dedup_key: 54a74f2e1a568ce4
---

# feat(资金返还): 新增资金返还（老项目）模块支持昆山维修资金老流程



- 新增 src/api/estate/maintenanceRefundOld.js，对接 /estate/maintenanceRefundOld 全部 15 个接口
- 复制现网资金返还列表页为 refundOld/index.vue，权限串改为 estate:maintenanceRefundOld:*
- 详情页选项目弹窗改用 listMaintenanceProject（老流程 current_state 12/13），business-name 换 estate:maintenanceRefundOld，新增只读返还方式（字典 refund_share_mode）
- 返还明细改按 maintenanceRefundId 读分摊快照，合计行使用服务端 houseCount/areaSum/amountSum/refundSum
- 逐户分摊弹窗改传 maintenanceRefundId+maintenanceObjectId，楼幢单元下拉走快照接口 listBusinessId
- 新增成功跳详情使用响应 data（文档约定），兜底兼容 msg

任务: 禅道 #2098

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->