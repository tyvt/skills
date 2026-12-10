# Static Asset Proxy /v3.0 Issue（记录）
A Suzhou Real Estate Monitoring V3 technical pattern where zhi2-web-admin static assets were incorrectly proxied through /v3.0 while the local 8080 gateway had no file service, fixed by an independent proxy and path normalization.

## Root cause
- /zhi2-dev and other static resources were incorrectly proxied to paths containing an extra /v3.0.
- The local 8080 gateway had no file service.

## Fix
- vite.config.js makes static resources use an independent proxy without appending /v3.0.
- env/.env adds VITE_APP_FILE_PROXY_ADDRESS pointing to the remote dev file service.
- resolveServerAssetUrl.js normalizes /v3.0/zhi2-dev/... to /zhi2-dev/....
- Access should use http://localhost:8081/zhi2-dev/... rather than a /v3.0 gateway address.

## Files and evidence
- Related files: zhi2-web-admin/src/components/AnnexUpload/components/ImageGrid.vue, zhi2-web-admin/src/utils/resolveServerAssetUrl.js, zhi2-web-admin/vite.config.js, zhi2-web-admin/src/views/institution/agencyPersonnel/components/AgencyPersonnelDetail.vue, and zhi2-web-admin/docs/price-filing-backend-issues.md.
- Audit status was valid; last checked 2026-11-29T00:16:30+08:00; the verdict matched the project source files.
- Evidence came from extracted source=cursor project=苏州市房地产监测V3 and source=苏州市房地产监测V3/184.md.
- Source session ID was 9fca34d7-37be-413a-b809-d8a56f769025; code baseline was none.

<!-- MEMORY_FIELDS
{
  "category": "technical_pattern",
  "name": "static_asset_proxy",
  "source_extraction_id": "e1f17110175340588f294cb12badf2ff",
  "version": 2,
  "memory_type": "entities"
}
-->