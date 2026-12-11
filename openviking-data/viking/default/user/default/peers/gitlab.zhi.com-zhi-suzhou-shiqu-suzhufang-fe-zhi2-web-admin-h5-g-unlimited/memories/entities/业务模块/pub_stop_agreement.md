# pubRegulatoryStopAgreement（公共监管协议终止模块）
zhi2-web-admin 中位于 `src/views/benefit/pubRegulatoryStopAgreement/` 的业务模块，处理 PubRegulatoryAgreementEnd 类型协议的列表与详情页面。
## 标识与文件
- 列表页 `index.vue` 的组件 name 为 `PubRegulatoryAgreementEnd`（第 7 行）。
- `businessName: 'PubRegulatoryAgreementEnd'` 同时出现在 `index.vue` 第 14 行与 `detail.vue` 第 156 行。
- 模块目录包含 `index.vue` 与 `detail.vue` 两个 Vue 文件。
## 详情表单
- `detail.vue` 表单含「基本信息」「管理银行」「共管单位」等区块，字段包括 projectName、manOrgType、manCompanyName、manCompanyCreditCode、manCompanyContactName、manCompanyContactPhone、workBankName、bankBranchManageName、regOrgType、regCompanyName、regCompanyContactName、regCompanyContactPhone、remark。
- 必填规则覆盖物业管理区域（projectName）、管理主体类型、单位名称、监管银行（workBankName）、开户网点（bankBranchManageName）、共管单位（regOrgType）等字段。
- `detail.vue` 的 operation-btn-group 以 `@save="submitForm"` 绑定保存，并设置 `:showEdit="false"`、`:cancelApproval="true"`、`:cancelSubmit="true"`。
## 提交逻辑
- `detail.vue` 自定义 `submitForm`（约第 742 行，debounce 500ms）：表单校验通过后按 `currentRoute` 设置 `agreementCategory`（PubRegulatoryStopAgreement 时为 `'0'`，否则 `'1'`）。
- formMode 为 `edit` 时调用 `updateXy`，否则调用 `addXy`；响应 code 200 时提示「修改成功」或「新增成功」，重置 `originForm` 并切到 view 模式。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited",
  "category": "业务模块",
  "name": "pub_stop_agreement",
  "source_extraction_id": "510a5d00c7c240aea5154f592de20e29",
  "version": 1,
  "memory_type": "entities"
}
-->