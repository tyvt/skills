---
decision_id: -G/zhi2-web-admin-a1e541a8-deploy_env
source_repo: 苏住房G/zhi2-web-admin
commit_sha: a1e541a8d2fca294757f62903d3bd37d923ee8f4
created: 2026-09-20
dedup_key: deploy_env:cc2aac921d6ab916
memory_type: deploy_env
---

# feat(preview): add home-v2 preview page and enhance testing utilities



- Introduced a new HTML file `home-v2-preview.html` for the V2 homepage preview, integrating Vue and Element UI for a responsive layout.
- Updated `.gitignore` to exclude generated reports and deployment version files.
- Added new scripts for image comparison and analysis in the `preview` directory, including utilities for color extraction, gap detection, and pixel analysis.
- Enhanced `package.json` with new dependencies for image processing and end-to-end testing.
- Created a dedicated Vite configuration file `vite.preview.config.js` for the preview environment, ensuring proper aliasing and mock data handling.
- Removed the old `report.html` file to streamline the project structure.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->