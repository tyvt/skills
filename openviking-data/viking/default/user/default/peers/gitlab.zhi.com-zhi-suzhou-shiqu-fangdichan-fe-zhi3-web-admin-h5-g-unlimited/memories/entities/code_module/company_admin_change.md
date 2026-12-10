# 摘要
# company_admin_change
company_admin_change is the company administrator detail and change workflow in the zhi2-web-admin Vue admin frontend, covering bus codes, edit permissions, and form payload rules.

## Bus Codes And APIs
- Filing detail bus codes are developer `qyglygl`, agency `jgglygl`, and leasing `zlglygl`; change detail bus codes are developer `qyglybg`, agency `jgglybg`, and leasing `zlglybg`.
- `contextBusCode` calls `resolveCompanyAdminContextBusCode($route, effectiveOrganType, changeActive)`: menu `meta.busCode` wins when consistent with context, otherwise fallback is by organ type.
- In change mode `flowSubmitApi` is `/company/companyAdminChange/submit` and `flowApprovalApi` is `/company/companyAdminChange/approval`; `flowBusId` uses `resolveCompanyAdminChangeId()`.
- `flowBusCode` and `appendixBusCode` both return `contextBusCode`; `changePermission` is `${moduleName}:companyAdminChange:change`.

## Edit And Change Rules
- ZenTao 2518: the agency company terminal has no direct edit or cancel entry; admin identity is handled only through change/transfer, and cancel remains on the supervisor terminal.
- ZenTao 2234 (reused for leasing in 2026-11): entrustee login has no admin-maintenance permission; legal-representative admins (`adminType '0'`) are maintained through company info change, and developer/leasing hide the change button.
- ZenTao 6782: this `biz_state` dictionary uses `3` for voided/cancelled rather than rejected, so voided details are read-only; change requires `bizState '2'` and edit requires `bizState '0'`.
- `agencyTransferLock` is true in change mode on the agency company terminal, locking fields auto-filled from the selected practitioner.

## Form Fields And Payload
- Required fields are `name`, `idType`, `idNumber`, and `phone` (matching `patterns.contactPhone`); agency mode adds `personnelType` and `householdAddress`.
- `companyBasicInfoShared.js` `ADMIN_READONLY_FIELDS` are `adminName`, `adminPhone`, `adminIdType`, and `adminIdNumber`: display-only and stripped from change save payloads because admin changes go through admin maintenance-change.
- `buildCompanyRecordChangeSavePayload` requires `administrativeArea`, maps `provinceCityArea` to it, then deletes `provinceCityArea`; `normalizeCompanyBasicForm` prefers `administrativeArea` over legacy `provinceCityArea`.
- `resolveShareholderListFromDetailPayload` reads `data.shareholderList` or `data.companyRecord?.shareholderList`; `isAgencyOrganType` and `isLeaseOrganType` compare lowercased `organType` to `agency` and `lease`.


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "category": "code_module",
  "name": "company_admin_change",
  "source_extraction_id": "c052db4d87424df2844949467d56ccc5",
  "version": 1,
  "memory_type": "entities"
}
-->