---
decision_id: -V3/zhi2-web-admin-1833ebc4-config
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 1833ebc44ab23ae4bfdd5ffe63182e443b21a950
created: 2026-09-28
dedup_key: config:7fdc11cbf4df49d8
memory_type: config
---

# feat(html2canvas): implement object-fit handling for images in canvas exports



- Added a new utility `html2canvasObjectFit.js` to handle CSS object-fit for images during canvas rendering.
- Integrated `applyObjectFitCoverToImages` function in `InfoCardDialog.vue` and `WorkCardDialog.vue` to ensure images maintain their aspect ratio when exported.
- Updated the `onclone` callback in `html2canvas` to apply object-fit adjustments for specific image selectors.

This enhancement prevents image distortion in screenshots by correctly applying the object-fit styles.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->