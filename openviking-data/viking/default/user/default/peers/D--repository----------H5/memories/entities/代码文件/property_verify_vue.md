# 产权核验页 propertyVerify.vue
`src/pages/leaseContract/propertyVerify.vue` 在租赁合同备案流程中生成并保存 `leaseContractId`，核验通过后跳转到房源信息页。

## 关键函数
- 第 41-55 行 `ensureContractId()` 先读 `draft.leaseContractId`，已有编号直接 `Promise.resolve(draft.leaseContractId)`；无缓存时用 `buildVerificationPayload(form, identity.applicantType)` 构造载荷，缺少 `administrativeArea` 则拒绝并返回 `行政区域无效`；随后调 `propertyRightVerification(payload)`，用 `resolveLeaseContractId(data)` 提取编号，无编号拒绝并返回 `未返回合同编号`，有编号则 `draft.setContractId(id)` 并返回编号。
- 第 57-60 行 `persistApplicantTypeIfNeeded(id)` 用 `buildApplicantTypePatch(id, identity.applicantType)` 生成补丁；有补丁调用 `saveLeaseContract(patch)`，否则返回 `Promise.resolve()`。
- 第 62-79 行 `next()`：`canNext.value` 为假时提示 `请填写完整产权信息`，`saving.value` 为真时直接返回；调用 `propertyRightVerification(payload)`，返回编号时 `draft.setContractId(id)` 并执行 `persistApplicantTypeIfNeeded(id)`，无编号时解析为空。
- `next()` 最后执行 `syncLocalDraft()` 和 `uni.navigateTo({ url: '/pages/leaseContract/stepHouseInfo' })`；异常被忽略，`finally` 中重置 `saving.value = false`。

## 检索命中与关联
- 2026-12-11 全仓/大目录 grep 被编排器拦截后，窄范围检索命中 `propertyVerify.vue:52 draft.setContractId(id)`、`propertyVerify.vue:70 if (id) draft.setContractId(...)`、`stores/draft.js:15 setContractId(id)`、`stores/identity.js:13 setLogin(info)`。
- 该页与附件页上传前需要的 `draft.leaseContractId` 直接相关；附件页缺少编号时提示 `请先完成产权核验`。

## 表单与字典（2026-12-12）
- 源码记录 `regions` 硬编码为 `['姑苏区', '工业园区', '高新区', '吴中区']`（4 项），`certTypes` 为 `['不动产权证', '房产证']`，`regionPlaceholder` 为 `'请选择行政区域'`；2026-12-12 页面曾实测 picker 显示兜底四项：姑苏区、苏州工业园区、苏州高新区、吴中区；同日后续实测 picker 已列出 10 个区域（不含「全部」）并可成功选中张家港市，兜底四项问题不复现。
- `form` 初值为 `{ region: '', certType: '不动产权证', certNo: '', ownerName: '', ownerIdNo: '' }`；`certNoLabel`/`certNoPlaceholder` 在房产证时显示「房产证号」「请输入房产证号」，否则显示「产权证书编号」「请输入产权证书编号」。
- `canNext` 要求 region、certNo、ownerName、ownerIdNo 四项均填写；下一步经 `leaseContractForm.js` 映射把中文 label 转为字典 dictValue。
- 硬编码行锚点：`:18` form 初值 certType、`:19` regions 4 项、`:25` certTypes、`:28-31` onRegionChange 按索引取值、`:151` 区域 picker、`:160` 证型 picker。
- 2026-12-12 调试确认 `POST /system/dictData/listByType` 返回 405，字典接口未生效；hop2 计划把 regions/certTypes 改为 `ref([])` 并从 `getDicts` 加载字典，但 hop2 文档在新增 `regionOption` 处被截断，后续步骤未展开。

## 暂存逻辑与修复验证（2026-12-12 实机验证）
- 第 106 行注释「暂存单续填：从列表带 id 进入时拉取已核验产权信息回填」；第 188-204 行 `confirmSave()` 先判 `saving.value`，经 `ensureContractId()` 取得 id，用 `buildPropertyDraftSavePayload(id, identity.applicantType, form)` 构造 body 调 `saveLeaseContract(body)`，成功后 `syncLocalDraft()`、关闭弹窗、toast「暂存成功」，600ms 延时跳转 `/pages/leaseContract/index`。
- 缺陷A（暂存后不返回列表）已修复并验证：原 `switchTab` 对非 tabBar 的 `/pages/leaseContract/index`（`src/pages.json:11` 普通页面，标题「租赁备案首页」，disableScroll）静默失败，导致 toast「暂存成功」后停留 propertyVerify；现改为 600ms 延时 `redirectTo`，2026-12-12 实机点击「确认」后返回列表页（缺陷A PASS）。
- 2026-12-12 验证：点击「暂存」直接弹出「是否暂存当前申请？」弹窗（按钮「继续填写」「确认」），不再出现原「请填写合同签订日期」错误；确认后 toast「暂存成功」。
- 缺陷B（未解决）：返回列表后「我的备案申请」显示 0 待提交、「没有数据哦~」，新草稿未出现；DB 显示草稿已落库但 APPLICANT_USER_ID 为 NULL（详见「暂存草稿列表隔离缺陷」实体）。

<!-- MEMORY_FIELDS
{
  "category": "代码文件",
  "name": "property_verify_vue",
  "source_extraction_id": "e5f51b16e6324166ba779fe68e3ddb20",
  "peer_id": "D--repository----------H5",
  "version": 6,
  "memory_type": "entities"
}
-->