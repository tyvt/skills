---
audit_status: valid
last_checked: 2026-11-29T11:23:00+08:00
verdict_note: V3 leaseContract/detail.vue-360有PartyDialog(13)、paymentMethodPay(16)、graduatedInstitutions(1)、maritalStatus(2)，支付方式非必填属实。
---
# 租金支付方式仅改显示承租字段非必填
苏州市房地产监测V3 中 leaseContract/detail.vue 表单 label 改为「租金支付方式」且 PartyDialog 部分字段前端非必填。

## 实现要点
- `detail.vue` 表单 label 改为「租金支付方式」（`paymentMethodPay` 字段名不变），校验提示同步改为「请选择租金支付方式-付 / -押」，样式注释同步更新
- `components/PartyDialog.vue` 的 `graduatedInstitutions` 与 `maritalStatus` 前端无 required 校验（仅学历必填）；全库检索确认仅出现在该弹窗与 e2e 测试，前端无其他强制校验
- 若后端拦截需调整对应后端 DTO，本仓库无后端代码

## 验证与归属
- 验证证据：src=苏州市房地产监测V3-leftover/103.md
- 涉及文件：zhi2-web-admin/src/views/presale/leaseContract/detail.vue、components/PartyDialog.vue、PartyTable.vue、e2e/presale/lease-contract-real-api-flow.spec.js
- 所属项目：苏州市房地产监测V3；来源会话：4c0423f1-628e-4000-b197-3d3749671921；代码基线：none

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "rent_pay_method_non_required",
  "source_extraction_id": "eb974d84ed2446a982b5539521f0ce63",
  "version": 2,
  "memory_type": "entities"
}
-->