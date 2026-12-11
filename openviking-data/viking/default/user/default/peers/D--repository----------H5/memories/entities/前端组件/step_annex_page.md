# 附件提交页面
记录 `src/pages/leaseContract/stepAnnex.vue` 的附件分类、提交逻辑与静态页面路由映射。

## 附件与提交
- 页面通过 `useDraftStore()` 和 `useAttachmentStore()` 管理草稿与附件，`agreed` 初始为 `false`。
- `files` 分类包括“房产证”（房产证.jpg）、“产权人身份证正面”（身份证正面.jpg）、“产权人身份证反面”（身份证反面.jpg）、“住房租赁合同”（空）和“其他材料（选填）”（补充协议.pdf、物业交割单.jpg）。
- `choose(e)` 调用 `uni.chooseImage({ count: 9 })`，将图片按文件名与路径追加到对应列表，并通过 `attachment.addFiles` 记录路径。
- `submitForm()` 未同意协议时提示“请阅读并同意服务协议”；同意后提交 `{ leaseContractId: draft.leaseContractId, attachmentIds: attachment.toIds() }`，成功提示“提交成功”并在 800ms 后跳转到 `/pages/leaseContract/index`。

## 路由映射
- `__routes` 将产权核验参考页映射到 `/pages/leaseContract/propertyVerify`，房屋信息页映射到 `/pages/leaseContract/stepHouseInfo`，租赁信息页映射到 `/pages/leaseContract/stepLeaser`，双方信息页映射到 `/pages/leaseContract/stepTenantry`，附件页映射到 `/pages/leaseContract/stepAnnex`。
- 首页映射为 `TAB:/pages/leaseContract/index`；申请详情到 `/pages/leaseContract/detailTenantry`，申请拒绝与通过页都回到 `/pages/leaseContract/index`，证书预览到 `/pages/leaseContract/certificate`。
- 承租方新增页映射到 `/pages/leaseContract/addPersonInfo?kind=lessee`，出租方新增页映射到 `/pages/leaseContract/addPersonInfo?kind=lessor`，`ROLE_TENANT` 与 `ROLE_LANDLORD` 都映射到 `/pages/leaseContract/propertyVerify`。

## 导航行为
- `go(key)` 对 `BACK` 调用 `uni.navigateBack()`，对 `TAB:` 路由调用 `uni.switchTab`，其他路由调用 `uni.navigateTo`，无映射时直接返回。
- `showSave` 与 `showRole` 初始均为 `false`；截断内容显示 `removeCoOwner(e)` 开始读取 `e.currentTarget`，后续逻辑不可见。

<!-- MEMORY_FIELDS
{
  "peer_id": "D--repository----------H5",
  "category": "前端组件",
  "name": "step_annex_page",
  "source_extraction_id": "a78da96f16394614ac947aea1eee40fe",
  "version": 1,
  "memory_type": "entities"
}
-->