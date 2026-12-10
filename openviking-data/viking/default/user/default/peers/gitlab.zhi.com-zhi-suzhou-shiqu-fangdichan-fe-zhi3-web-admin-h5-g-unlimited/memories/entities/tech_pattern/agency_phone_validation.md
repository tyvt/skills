# 中介电话校验
zhi3 中介档案变更表单用可复用的联系电话校验器校验法人电话和办公电话字段，并保留未改动的后端脱敏值。

## 规则绑定
- 在 `zhi2-web-admin/src/views/company/companyRecordAgency/change/detail.vue` 中，`legalPersonPhone` 有一条必填规则，提示信息为 `法定代表人联系电话不能为空`，并在失焦时应用 `contactPhoneValidator('legalPersonPhone')`。
- `adminPhone` 只有必填提示 `管理员联系电话不能为空`；`officePhone` 在失焦时使用 `contactPhoneValidator('officePhone')`。
- 必填规则覆盖 `legalPersonName`、`legalPersonIdType`、`legalPersonIdNumber`、`adminName`、`adminIdType`、`adminIdNumber` 和 `registeredAssets`；非租赁机构还要求 `brandId` 和 `businessAddress`。

## 校验器行为
- 当 `value === this.originForm[field] || value === this.beforeForm[field]` 时，`contactPhoneValidator(field)` 跳过格式校验，因此包括 `136****5155` 这类后端脱敏值在内的未改动 API 值都能通过。
- 空值被校验器接受，交由必填规则处理。
- 改动后的非空值用 `this.patterns.contactPhone` 校验；失败时调用 `new Error('请输入正确的联系电话')`。
- 仅当 `sourceCompanyRecordId` 为真时，`validateDetailRequiredParams()` 在 `formMode === 'add'` 时返回 true，否则要求 `companyRecordChangeId`。
- 新建的 add 表单模式会调用 `loadSourceRecord()`。

## 当前表单证据
- 2026-12-09，agent-browser 会话 `zentao7389-cc910e265cf3` 位于 `http://localhost:8103/#/jjjg/agencyRecordChange/add?formMode=add&backUrl=%2Fjjjg%2FagencyRecordChange&id=2101482338589515778`。
- 电话输入框显示 `请输入联系电话`，值为 `13771896542`；`请输入公司联系电话` 为空；`AgencyRecordChangeDetail` 的 Vue 表单数据为 `legalPersonPhone: "13771896542"` 和 `officePhone: ""`。
- 被检查的源文件修订版本为 `55cb095684924bef8359c429bf61afafd91e2bce5dfcc42a5fae4ad21e40a840`，共 370 行；读取了第 178-232 行。

## Origin Form Initialization
- `originForm` must be initialized for the phone validator's unchanged-value skip check to work on backend-masked phone values such as `136****5155`.
- 2026-12-10 的 bug7389 修复在 `zhi2-web-admin/src/views/toB/agencyRecord/detail.vue` 新增 `beforeForm` 基线（第 42 行通过 `:before-form` 传入，约第 330-331、348-352 行初始化），第 277 行校验器判断 `value === this.originForm[field] || value === this.beforeForm[field]`，使未改动的后端脱敏电话（如 `135****2217`）通过校验；`originForm` 通过 `Object.assign({}, this.form)` 在约第 331、361 行赋值。
- In `zhi2-web-admin/src/views/company/companyRecordAgency/change/detail.vue`, `originForm` is assigned at lines 275 and 308 via `{ ...this.form }`, and read by the validator at line 212 (`value === this.originForm[field] || value === this.beforeForm[field]`).

<!-- MEMORY_FIELDS
{
  "category": "tech_pattern",
  "name": "agency_phone_validation",
  "source_extraction_id": "d30c7addd2af4008aeaa779955b97150",
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "version": 3,
  "memory_type": "entities"
}
-->