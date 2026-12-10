# User Statistics Project Detail Link Bug（记录）
The Property Management Area column in user statistics was changed from plain text into a link that opens project details.

## Description
- In zhi2-web-admin/src/views/property/userStatistics/index.vue, the "Property Management Area" column (complexName) was originally type text and did not jump to project details.
- Triggering the jump lacked projectId and caused an invalid-parameter warning.
- The fix was audited as valid on 2026-11-27T13:46:22+08:00; this Vue file contains getRouterPathByFilePath, complexName, and handleViewProject.

## Solution
- Imported getRouterPathByFilePath into the Vue file.
- Changed complexName to type:'link' so it triggers handleViewProject.
- Opened building/project/detail with projectId and query formMode:'view'.
- If projectId is missing, an invalid-parameter warning is displayed.

## Verification and Ownership
- Verification evidence: extracted source=cursor, project=惠山二期G, cursor session 00d6a1e4-2062-4ab5-8de7-905e9b2376e6.
- Related files: zhi2-web-admin/package.json, zhi2-web-admin/src/views/property/userStatistics/index.vue, zhi2-web-admin/src/views/property/ctUserIdentityApply/bindTable.vue, zhi2-web-admin/src/views/property/ctUserIdentityApply/index.vue, zhi2-web-admin/src/views/property/ownerBindQuery/index.vue, zhi2-web-admin/src/views/building/project/index.vue, zhi2-web-admin/src/views/property/complex/components/rangeTable.vue, zhi2-web-admin/src/mixins/listMixins.js.
- Belongs to project: 惠山二期G.

<!-- MEMORY_FIELDS
{
  "category": "bug_fix",
  "name": "complex_link_bug",
  "source_extraction_id": "a0496bf14a024e0b83b3173f41213caa",
  "version": 2,
  "memory_type": "entities"
}
-->