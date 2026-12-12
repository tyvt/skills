# 租赁合同备案C端接口映射
苏州市区租赁一件事H5 的 C 端租赁合同备案（Story1546，接口范围 3.1–3.11）接口封装、列表展示与草稿约定如下，表单字段映射详见 `lease_contract_mapping`。

## 接口
- src/api/leaseContract.js：路径前缀 `/leaseContract/c`，数据按登录态隔离、前端不传 userId。
- src/api/dict.js（2026-12-12 新增）：字典查询封装，供 leaseContractForm.js 与 propertyVerify.vue 优先取字典值并回退常量。
- 通用接口：captcha（/user/captcha）、login（/user/login）、propertyRightVerification、verificationInfo、save、detail、mine、submit、certificate、extensionSave。
- 分组接口：lessee/lessor 各有 list、add、update、delete；coOwner 有 save、list。
- save（src/api/leaseContract.js:12）为 request({ url: ${P}/save, data })，applicantType（useIdentityStore，1 出租人 / 2 承租人）作为保存入参。
- src/utils/leaseContractForm.js：buildPropertyDraftSavePayload(leaseContractId, applicantType, form) 在 :79（产权验证步草稿保存），buildLeaseSavePayload(leaseContractId, applicantType, leaseForm) 在 :158（租赁信息步保存，signDate 在 :163）。
- src/composables/useLeaseContractDetail.js：详情页用 detail 加载，isRejected 对应「已驳回」、isApproved 对应「已备案」，goCertificate 跳 `/pages/leaseContract/certificate?id=...`。

## 列表展示
- 设计约定 applyDate 展示用 `yyyy-MM-dd`；接口值形如 `2026-10-12T20:54:40.000+08:08` 为服务端 Date 默认 JSON 序列化，列表 UI 已用 formatApplyDate 截成 `2026-10-12`；如需与 Network 一致可在后端 `MineItemVo.applyDate` 加 `@JsonFormat(pattern = "yyyy-MM-dd")`。
- C 端列表申请人身份为空（PC/窗口/旧数据）时显示「—」。

## 草稿
- src/stores/draft.js：5 步表单草稿 + BIZ_STATE 暂存态（Story1546），state 含 leaseContractId、bizState、currentStep、houseInfo、leaseInfo、partiesInfo、attachmentIds；动作含 setContractId、patch、reset。

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "租赁合同C端接口映射",
  "source_extraction_id": "b3c9421dfa0b4c0b95566722747979f1",
  "version": 11,
  "memory_type": "entities"
}
-->