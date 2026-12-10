# 记录 验证ReceiptDetailTable

---
audit_status: valid
last_checked: 2026-11-26T16:22:05+08:00
verdict_note: VerificationReceiptDetailTable(38)、pubReceiptVerificationDetail(23)、receiptVerifyFilter(14) 均在真实代码确认，筛选参数修复属实。
---
# VerificationReceiptDetailTable
一个用于渲染回执核验详情表的 Vue 组件。
## 行为
- queryParams 包含 receiptVerifyFilter:1，以自动附加筛选条件。
- 列表请求在调用 /benefit/pubReceiptVerificationDetail/page 时展开 ...this.queryParams。
## 修复
- 在 queryParams 中添加 receiptVerifyFilter:1，使页面请求自动携带该筛选条件。

<!-- MEMORY_FIELDS
{
  "category": "vue_component",
  "name": "verification_receipt_table",
  "source_extraction_id": "e0181ed368f74bb2ace2c92ca2241393",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "category": "vue_component",
  "name": "verification_receipt_table",
  "source_extraction_id": "e0181ed368f74bb2ace2c92ca2241393",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "category": "vue_component",
  "name": "verification_receipt_table",
  "source_extraction_id": "e0181ed368f74bb2ace2c92ca2241393",
  "version": 1,
  "memory_type": "entities"
}
-->