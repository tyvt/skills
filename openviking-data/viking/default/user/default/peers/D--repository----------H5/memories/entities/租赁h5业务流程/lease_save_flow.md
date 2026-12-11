# 租赁 H5 草稿与暂存流程
记录租赁备案 H5 各步骤页对 draft store、暂存确认弹窗与合同编号确保的实现。

## 草稿状态与通用模式
- 多个步骤页通过 `useDraftStore()`（从 `'../../stores/draft'` 导入）获取 draft：propertyVerify.vue、stepLeaser.vue、stepHouseInfo.vue、stepTenantry.vue、stepAnnex.vue。
- stepLeaser.vue 的 `next()` 执行 `draft.patch({ leaseInfo: { ...form } })` 后跳 `/pages/leaseContract/stepTenantry`。
- stepHouseInfo.vue 用 `verify = computed(() => draft.houseInfo || {})`，其 `next()` 执行 `draft.patch({ houseInfo: { ...verify.value, ...form } })` 后跳 `/pages/leaseContract/stepLeaser`。
- stepTenantry.vue、stepLeaser.vue、stepHouseInfo.vue、stepAnnex.vue 均含 `id="draft-confirm-modal"` 的暂存确认弹窗，标题为“是否暂存当前申请？”。

## propertyVerify 保存流程
- `syncLocalDraft()` 执行 `draft.patch({ currentStep: 1, houseInfo: { ...form } })`。
- `ensureContractId()`：`draft.leaseContractId` 存在则直接返回；否则 `buildVerificationPayload(form)`，缺 `administrativeArea` 时 reject “行政区域无效”，调 `propertyRightVerification(payload)` 后用 `resolveLeaseContractId(data)` 取编号，取不到时 reject “未返回合同编号”，成功则 `draft.setContractId(id)`。
- `openSaveModal()`：`saving` 为真时返回；`hasMinVerificationInput(form)` 为假时 toast “请先填写行政区域与证书编号、证件号”；否则 `showSave.value = true`。
- `confirmSave()`：`saving` 防重，置真后 `ensureContractId()` 成功时用 `buildPropertyDraftSavePayload(id, identity.applicantType, form)` 调 `saveLeaseContract(body)`，再 `syncLocalDraft()`、关弹窗、toast “暂存成功”，600ms 后 `switchTab('/pages/leaseContract/index')`，`finally` 复位 `saving`。
- `next()`：校验 `canNext.value`，否则 toast “请填写完整产权信息”；`saving` 防重；调 `propertyRightVerification(payload)`，成功时若返回编号则 `draft.setContractId(id)`，`syncLocalDraft()` 后跳 `/pages/leaseContract/stepHouseInfo`，异常静默 catch，`finally` 复位 `saving`。

## 附件页提交
- stepAnnex.vue 的 `submit()` 用 `{ leaseContractId: draft.leaseContractId, attachmentIds: attachment.toIds() }` 调用提交接口。


<!-- MEMORY_FIELDS
{
  "peer_id": "D--repository----------H5",
  "category": "租赁H5业务流程",
  "name": "lease_save_flow",
  "source_extraction_id": "82a91029e7af46838d2ae0b1d553622d",
  "version": 1,
  "memory_type": "entities"
}
-->