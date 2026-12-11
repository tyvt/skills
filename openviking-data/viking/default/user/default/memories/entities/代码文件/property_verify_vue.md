# 产权核验页面 propertyVerify.vue
src/pages/leaseContract/propertyVerify.vue 是租赁合同备案产权核验页面，负责核验产权、生成或确认合同编号并在下一步写入申请身份。

## 行为
- 片段显示 draft.patch({ currentStep: 1, houseInfo: { ...form } }) 会暂存当前产权表单到草稿并把 currentStep 置为 1。
- ensureContractId() 在 draft.leaseContractId 已存在时直接返回该编号，否则用 buildVerificationPayload(form, identity.applicantType) 构造入参。
- administrativeArea 无效时返回 reject({ msg: '行政区域无效' })；propertyRightVerification 后 resolveLeaseContractId 无 id 时返回 reject({ msg: '未返回合同编号' })，有 id 时 draft.setContractId(id)。
- persistApplicantTypeIfNeeded(id) 用 buildApplicantTypePatch(id, identity.applicantType) 生成 patch，有 patch 时调用 saveLeaseContract，否则返回已 resolved 的 Promise。
- next() 检查 canNext 与 saving；未填完整时 toast「请填写完整产权信息」，进行中时直接返回。

## 结果跳转
- next() 依次执行 propertyRightVerification、设置合同编号、持久化申请身份、syncLocalDraft，然后 uni.navigateTo 到 `/pages/leaseContract/stepHouseInfo`。
- next() 的 catch 为空处理，核验或保存异常不会进一步抛出。

## 申请身份记录
- 2026-12-11 曾确认字段名不一致：保存 payload 传 applicantIdentity、备案列表读取 applicantType、产权核验建档接口未携带申请身份；早期记录称 propertyVerify.vue 的 confirmSave 将 identity.applicantType 传给 buildPropertyDraftSavePayload。
- 2026-12-11 修复 applicantType 未落库：buildPropertyDraftSavePayload 增加 applicantType: applicantIdentity || undefined（原暂存体字段名错误），新增 buildApplicantTypePatch 生成仅含申请身份的局部 patch，产权核验「下一步」写入 applicantType。

<!-- MEMORY_FIELDS
{
  "category": "代码文件",
  "name": "property_verify_vue",
  "source_extraction_id": "8c1095ce0d6c4db88e9a235e11e3273c",
  "version": 1,
  "memory_type": "entities"
}
-->