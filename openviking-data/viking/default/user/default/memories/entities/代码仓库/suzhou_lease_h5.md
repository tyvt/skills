# 苏州市区租赁一件事H5仓库
本地前端仓库，路径 D:\repository\苏州市区租赁一件事H5。

## 定位
- 租赁合同备案页面在 `src/pages/leaseContract`，工具映射在 `src/utils/leaseContractForm.js`，草稿状态在 `src/stores/draft.js`。
- 备案 5 步流程见 `step_houseinfo_vue`，字段映射见 `lease_contract_mapping`。

## 全局样式
- `src/App.vue` 经 G2 中性化：`.app-root` 仅提供透明块级容器（`display: block`），不设置背景、宽度、圆角、边距。
- 布局与背景由页面设计稿根容器 `max-w-[390px] mx-auto` 自行控制；Tailwind 由本地 `postcss/tailwind.config.js` 构建（2026-12-11 确认）。

## 暂存与继续填写链路
- `src/pages/leaseContract/propertyVerify.vue` 于 2026-12-12 改造后新增 `onLoad`（从 `@dcloudio/uni-app` 导入）读取续填 id、新增回填函数，并在 `onMounted` 两字典加载完成（certType 的 finally）后调用 `tryRefillDraft()`；有暂存 id 时第一步进页面即拉 `verificationInfo` 回填，`next()` 每次仍走 `propertyRightVerification` 重新核验（即使数据未改）。
- 改造前 `onMounted`（约 78-96 行）仅加载区域/证件类型字典，失败时保留兜底项，无回填逻辑。
- 兜底区域项：姑苏区=8、苏州工业园区=9、苏州高新区=10、吴中区=6；证件类型：不动产权证=0、房产证=1；`canNext` 要求区域、产权证书编号、产权人姓名、产权人证件号码均有值。
- `src/pages/leaseContract/index.vue` 的 `openItem` 于 2026-12-12 改造后「待提交」改跳 `propertyVerify?id=xxx` 续填；改造前（约 55-60 行）无论单据状态都按 `applicantType` 跳 `detailTenantry`/`detailLeaser` 详情页，暂存单无法继续填写。
- 已引入回填/暂存工具函数：`buildApplicantTypePatch`、`buildPropertyDraftSavePayload`、`buildVerificationPayload`、`hasMinVerificationInput`、`resolveLeaseContractId`。

## 关联记录
- 页面拆分记录：`propertyVerify.vue`、`index.vue`、`repeatRecord.vue`、`stepHouseInfo.vue`；propertyVerify 页保存流程见 `产权验证页保存流程`。
- 接口、列表展示与草稿约定见 `租赁合同备案C端接口映射`，合同编号精度问题见 `租赁合同合同编号精度问题`；请求封装、附件提交页与附件存储的细节分别见 `租赁合同请求封装`、`附件提交页与附件存储`。

<!-- MEMORY_FIELDS
{
  "category": "代码仓库",
  "name": "suzhou_lease_h5",
  "source_extraction_id": "0740bb4d330c4b97a7954a8626696935",
  "version": 16,
  "memory_type": "entities"
}
-->