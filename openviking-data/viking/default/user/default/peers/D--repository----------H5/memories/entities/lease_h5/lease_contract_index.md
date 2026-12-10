# Lease Contract Index（记录）


# Lease Contract Index
Vue page component for the story1546 lease H5 application list and route dispatch.

## Behavior
- `src/pages/leaseContract/index.vue` defines tabs `待提交`, `审核中`, `已备案`, and `已驳回`, with `active` initially 0.
- On mount it calls `mine()` from `../../api/leaseContract` and stores `data.list` in the page list; `start()` navigates to `/pages/leaseContract/selectIdentity`.
- `open(item)` navigates to `/pages/leaseContract/detailTenantry?id=<id>` when `item.bizState === '2'` and to `/pages/leaseContract/detailLeaser?id=<id>` otherwise.
- `confirmRole()` closes the role popup, calls `identity.setApplicantType(pick.value)`, and navigates through `../step0-verify/PropertyVerifyStep1.html`; `cancelRole()` closes the popup and resets `pick` to `'1'`.
- The page includes DOM helpers `removeCoOwner` and `removeFile`, and aliases `selectRole` to `go`.

## Static Route Map
- The page maps legacy static HTML routes to uni-app pages, including propertyVerify, stepHouseInfo, stepLeaser, stepTenantry, stepAnnex, detailTenantry, certificate, the home tab, and application detail/rejected/approved screens; `ROLE_TENANT` and `ROLE_LANDLORD` also map to propertyVerify.
- `../tenant-add-personal/TenantAddPersonal.html` maps to `/pages/leaseContract/addPersonInfo?kind=lessee` and `../tenant-add-company/TenantAddCompany.html` maps to `/pages/leaseContract/addPersonInfo?kind=lessor`.
- `go('BACK')` calls `uni.navigateBack()`, `TAB:` routes call `uni.switchTab()`, and other routes call `uni.navigateTo()`.


<!-- MEMORY_FIELDS
{
  "peer_id": "D--repository----------H5",
  "category": "lease_h5",
  "name": "lease_contract_index",
  "source_extraction_id": "dbad286e927a401f94d965095af406fe",
  "version": 1,
  "memory_type": "entities"
}
-->