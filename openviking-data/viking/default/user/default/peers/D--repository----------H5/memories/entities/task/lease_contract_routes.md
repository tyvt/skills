# 租赁合同流程路由映射
2026-12-11 在 `D:/repository/苏州市区租赁一件事H5` 的 `src/pages/leaseContract/` 下检索发现，Vue 页面通过 `__routes` 把旧 HTML 页面映射到 uni-app 路由。

## 页面跳转
- `stepTenantry.vue:12` `next()` 跳转 `/pages/leaseContract/stepAnnex`，`addParty(kind)` 跳转 `/pages/leaseContract/addPersonInfo?kind=` + kind。
- `stepLeaser.vue:19` `next()` 先 `draft.patch({ leaseInfo: { ...form } })`，再跳转 `/pages/leaseContract/stepTenantry`。

## 路由映射
- 备案步骤：`step0-verify/PropertyVerifyStep1.html`→`/pages/leaseContract/propertyVerify`，`step1-property/PropertyInfoStep1.html`→`stepHouseInfo`，`step2-lease/LeaseInfoStep2.html`→`stepLeaser`，`step3-parties/PartiesInfoStep3.html`→`stepTenantry`，`step4-attachment/AttachmentStep4.html`→`stepAnnex`。
- 首页与结果：`home/RentalHome.html`→`TAB:/pages/leaseContract/index`，`application-detail/ApplicationDetail.html`→`detailTenantry`，`application-rejected.html` 与 `application-approved.html`→`index`。
- 当事人与证书：`tenant-add-personal/TenantAddPersonal.html`→`addPersonInfo?kind=lessee`，`tenant-add-company/TenantAddCompany.html`→`addPersonInfo?kind=lessor`，`certificate-preview/CertificatePreview.html`→`certificate`。
- 角色入口：`ROLE_TENANT` 与 `ROLE_LANDLORD` 均→`/pages/leaseContract/propertyVerify`。

<!-- MEMORY_FIELDS
{
  "peer_id": "D--repository----------H5",
  "category": "task",
  "name": "lease_contract_routes",
  "source_extraction_id": "fd7a89b4a3d241c7b3e1bb9d4ea514b2",
  "version": 1,
  "memory_type": "entities"
}
-->