# 摘要
# certificate_pages
Certificate list and detail pages in zhi2_web_admin handle construction-land-use and state-owned-land certificates for Suzhou Real Estate Monitoring V3.

## Files
- Certificate list/detail views are under `src/views/projectManagement/certificate/consLic/` and `.../stateLandLic/`, each with `index.vue`, `detail.vue`, `changeDetail.vue`, and `components/` including `LicTable`, `StateTable`, and `ConsLicBuildTable`.

## APIs
- consLic APIs use `/presale/consLic/page`.
- stateLandLic APIs use `/presale/stateLandLic/detail`, `/presale/stateLandLic`, `/presale/stateLandLic/selectOneByLand`, and `/presale/stateLandLic/delete`, with `stateLandLicIds` and permission `presale:stateLandLic:remove` for deletion.

## Routing
- `src/constants/todoRouteRegistry.js` maps todo codes `060601` to `projectManagement/certificate/consLic/detail`, `060604` to `stateLandLic/detail`, `060605` to `stateLandLicChange/detail`, and `060608` to `consLicChange/detail`.
- Certificate list routes are driven by backend menu `meta.filePath` and `/system/menu/getRouters`.
- Direct hash navigation paths are `/#/projectmanage/certificate/consLic` and `/#/projectmanage/certificate/stateLandLic`.


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "category": "code_component",
  "name": "certificate_pages",
  "source_extraction_id": "ee2748f3607c46138df78963bdac38a4",
  "version": 1,
  "memory_type": "entities"
}
-->