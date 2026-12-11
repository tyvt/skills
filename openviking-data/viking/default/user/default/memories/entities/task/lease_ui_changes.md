# 租赁合同 H5 界面变更
这是 `D:/repository/苏州市区租赁一件事H5` 中租赁合同页面头部、遮罩滚动与弹窗文案的实现记录。

## 页面头部与遮罩
- 租赁页头用 `bg-light-surface/95`、`border-light-outline-variant/30`、`px-page-margin`；2026-12-09 从 10 页移除自定义 sticky navbar，保留内容区 header，12 文件 `sticky top-0 z-20` 剩 0。
- 2026-12-10 六个 leaseContract 页遮罩加 `@touchmove.stop.prevent` 防背景滚动，但仅 touchmove 不挡桌面滚轮/触控板；弹窗打开时滚轮使 scrollY 100→353。
- 2026-12-10 六个浮层加 `@wheel.stop.prevent`（touchmove=6、wheel=6）并复编译 exit 0；文件为 `index.vue`、`propertyVerify.vue`、`stepAnnex.vue`、`stepHouseInfo.vue`、`stepLeaser.vue`、`stepTenantry.vue` 各一行，共 6 增 6 删。

## 弹窗标识与文案
- 角色弹窗 id 为 `role-select-modal`；草稿弹窗用 `draft-confirm-modal`、`role="dialog"`、`aria-modal="true"`，遮罩 `fixed inset-0 z-50`；依据 2026-12-10 pass/85/无 P0 且人工 `plan_confirm` 为 "Confirm Implementation" 的计划。
- 2026-12-11 `stepHouseInfo.vue` 暂存弹窗标题“是否暂存当前申请？”，说明“暂存后可在「我的备案申请」待提交列表中随时继续填写与提交。”；“继续填写”关闭，另一确认按钮跳 `../home/RentalHome.html`。

<!-- MEMORY_FIELDS
{
  "category": "task",
  "name": "lease_ui_changes",
  "source_extraction_ids": [
    "e3e886a7dbd64edeb37e7d378045468c",
    "f1de039100784cafb19bc964722492db"
  ],
  "version": 1,
  "memory_type": "entities"
}
-->