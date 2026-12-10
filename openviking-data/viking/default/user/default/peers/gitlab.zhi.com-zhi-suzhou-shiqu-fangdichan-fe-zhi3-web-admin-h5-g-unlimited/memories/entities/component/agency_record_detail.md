# agency record detail（实体记录）


# agency_record_detail

技术记忆（agency_record_detail）。

# Agency Record Detail
toB/agencyRecord/detail.vue is the agency record detail view in zhi2-web-admin with mode-aware change form handling.

## Change Handling
- `changeDetailLoadTrigger` returns `[formMode, companyRecordChangeId, showChangeForm].join(':')`.
- `recordChangeRouteFilePath` returns the route meta `filePath` or defaults to `'toB/agencyRecord/detail'`.
- `activeChangeRouteId` resolves `$route.query.id`, `$route.params.tableid`, and `getId()` through `resolveChangeId(...)` or returns `undefined`.
- `showChangeForm()` returns false for lease organizations, true for `isChange` or `formMode === 'edit'`, and true in view mode when `activeChangeRouteId` exists.
- Lease opening-information changes use the separate `zljg/leaseRecordChange/detail` page; this view does not perform in-page changes for leases.

## Form State
- `isLeaseOrgan()` uses `isLeaseOrganType(this.resolvedOrganType || this.form.organType)`.
- `isFormDisabled()` returns true in view mode and otherwise checks `resolveAgencyChangeToolbarBizState(this.form) !== '0'`.
- `formMode()` returns `$route.query.formMode || 'view'`.

## Observed Access
- On 2026-12-10, opening `http://localhost:8098/#/toB/agencyRecord/detail?formMode=view` redirected to `http://localhost:8098/#/login?redirect=%2FtoB%2FagencyRecord%2Fdetail%3FformMode%3Dview`.


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "category": "component",
  "name": "agency_record_detail",
  "source_extraction_id": "53504acbd1d3476f97dc81791fce981d",
  "version": 1,
  "memory_type": "entities"
}
-->