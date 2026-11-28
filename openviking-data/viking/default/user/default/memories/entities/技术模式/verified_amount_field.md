---
audit_status: valid
last_checked: 2026-11-28T05:18:13+08:00
verdict_note: 实机全库核对：涉及文件命中 4/4（VerificationReceiptDetailDialog.vue、bookDetailDialog.vue、index.vue、zs-table-column.vue），关键符号命中 9/11（hasVerifiedAmount、pickVerifiedAmount、pubRevenueContract、contractSelectColumns），代码现
---
# 核销金额列须弃旧字段取新字段
园区物管2.0 核销金额列统一使用新字段 `hasVerifiedAmount`，不再兼容旧字段。

## 问题描述
- 合同/通知书选择弹窗核销金额列原兼容 `verifiedAmount`/`writeOffAmount` 旧字段，易取错值

## 解决方案
- `contractSelectColumns` 与 `noticeSelectColumns` 核销金额列 `prop` 改为 `hasVerifiedAmount` 并经 `amountFormatter` 格式化
- `pickVerifiedAmount` 仅取 `row.hasVerifiedAmount`，移除旧字段兜底
- 依赖接口 `/benefit/pubRevenueContract/pageReceiptRevenueContract` 返回 `hasVerifiedAmount` 字段

## 验证与归属
- 验证证据：extracted source=cursor project=园区物管2.0
- 涉及文件：src/views/benefit/pubVerificationReceipts/components/VerificationReceiptDetailDialog.vue、src/views/benefit/pubVerificationReceipts/index.vue、src/views/benefit/pubManualBookkeeping/components/bookDetailDialog.vue、src/components/zs-table-column/zs-table-column.vue
- 所属项目：园区物管2.0；代码基线：none
- 来源会话：5e7474f2-650a-42f0-8f20-80148c8c43d8

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "verified_amount_field",
  "source_extraction_id": "cc4acf3026944bc4a35a55640ad46ac4",
  "version": 2,
  "memory_type": "entities"
}
-->