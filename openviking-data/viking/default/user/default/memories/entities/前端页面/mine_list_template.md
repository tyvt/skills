# 备案申请列表模板
租赁H5 我的备案申请列表模板定义了四态标签、统计计数、状态徽标、申请日期与租期展示以及条目跳转逻辑。

## 状态与统计
- `TAB_LABELS = ['待提交', '审核中', '已备案', '已驳回']`。
- `counts = ref({ 待提交: 0, 审核中: 0, 已备案: 0, 已驳回: 0 })`。
- 列表通过 `statusBadgeClass(label)` 生成状态徽标 class，并显示 `item.statusLabel`。

## 条目展示
- 申请日期用 `formatApplyDate(item.applyDate)` 格式化。
- 租期在 `item.leasePeriod` 存在时显示 `租期 ${item.leasePeriod}`，否则为空字符串。
- 模板展示 `item.houseAddress || '—'`，并用 `item.leaseContractId` 作为 key。
- 模板还展示 `applicantLabel(item.applicantType)` 对应的申请身份标签。

## 跳转逻辑
- `openItem(item)` 先取 `const id = item.leaseContractId`。
- `openItem(item)` 按 `item.applicantType === '2' ? 'detailTenantry' : 'detailLeaser'` 决定跳转页面。


<!-- MEMORY_FIELDS
{
  "category": "前端页面",
  "name": "mine_list_template",
  "source_extraction_id": "f45031adcbb34bda9f57a06e11abd3b7",
  "version": 1,
  "memory_type": "entities"
}
-->