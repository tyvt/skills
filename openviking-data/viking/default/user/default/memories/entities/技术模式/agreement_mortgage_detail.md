# 带押过户协议签署详情页 agreementMortgage/detail.vue
淮安存量房 zhi2-web-admin 中待过户/带押过户协议签售页面，是本轮监管划转金额计算修复的真实 bug 页面（非 agreement/detail.vue）。

## 页面与字段
- 路径：zhi2-web-admin/src/views/v1/presale/stock/agreementMortgage/detail.vue（共 607 行）
- 资金监管类型 regulatoryType：el-select（第 66 行），字典 SH_STOCK_FUND_REGULATORY_TYPE 加载 regulatoryTypeOptions；修复前无 @change 处理器，2026-12-11 已在该行加 @change=“setregulatory”
- 监管金额 regulatoryAmount：el-input（第 73-83 行），v-money:2，disabled 条件 2026-12-11 由 `form.regulatoryType != '1'` 改为 `!form.contractAmount || String(form.regulatoryType) !== '1'`（第 77-78 行），@input/@blur 调 moneyCalculation（第 80 行），单位元
- 自行划转金额 transferAmount：el-input（第 87-95 行），v-money:2，disabled 硬编码，单位元
- form 初始 regulatoryType/regulatoryAmount/transferAmount 均为 undefined；校验规则见第 474/492 行

## 银行选择方法
- 第 593-595 行 showBankName() 将 this.bankNameDialogVisible 设为 true。
- 第 597-604 行 setSupervisionOfBank(row) 将 row 的 bankName、regulatorySubAccount、accountId、orgNo、bankNo、eorgId 分别写入 this.form.regulatoryBankName、this.form.regulatorySubAccount、this.form.accountId、this.form.orgNo、this.form.regulatoryBankNo、this.form.eorgId。

## 缺陷与修复
- 2026-12-11 修复前确认：该页无 moneyCalculation、无监管类型变化处理器、无 form.contractAmount/form.regulatoryAmount 字段级 watch
- watch 原有 cardValue（第 536-543 行），值为 3 或 4 时调 paymentTable.init()；2026-12-11 新增字段级 watch（第 539/543 行）监听 form.contractAmount/form.regulatoryAmount 调 moneyCalculation
- init() 调 initDict() 与 getDetail()；getDetail() 合并接口数据、设 hasAdvanceDraw="0"、保存 originForm（2026-12-11 修复后再调 moneyCalculation 重算，第 584 行）；submitForm 设 agreementType="1" 后调 updateAgreement
- 2026-12-11 已参照 agreement/detail.vue 补齐：@change→setregulatory、setregulatory 含 "2" 全额与 "1" 清空分支、按监管类型分支计算（moneyCalculation 第 597-603 行）、字段级 watch、@input 与 getDetail 后重算
- 2026-12-11 四处增量 edit 完成，grep 复核 @input、disabled 新条件、字段级 watch、setregulatory/moneyCalculation 均到位；方案复核 84 分无 P0，用户已确认实施

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "agreement_mortgage_detail",
  "source_extraction_id": "62e2a557bf8640378a7fbd8c1f2bc8e2",
  "version": 3,
  "memory_type": "entities"
}
-->