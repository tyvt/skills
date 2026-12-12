---
decision_id: -G/zhi2-web-admin-cc7ea3d7-config
source_repo: 苏住房G/zhi2-web-admin
commit_sha: cc7ea3d7e522cac6bd46aacb3c78dbb2b1a34a6c
created: 2026-09-20
dedup_key: config:2c20188d063ca011
memory_type: config
---

# feat(preview): add various measurement and analysis scripts for chart visuals



- Introduced multiple new scripts in the `preview` directory for analyzing chart visuals, including `chartgeom.mjs`, `linevals.mjs`, `probe-donut.mjs`, `probe-pb.mjs`, `probe-pbbars.mjs`, `probe-pbcontent.mjs`, `probe-pbmeasure.mjs`, `probe-sample.mjs`, `xlabels.mjs`, and a service starter `serve.mjs`.
- Each script provides functionality for measuring and comparing design versus actual rendered charts, including color detection, bounding box calculations, and pixel sampling.
- Enhanced the `verify.mjs` script to support dynamic preview URLs for testing.
- Updated the `mock` data in `home.js` to reflect new values for chart comparisons.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->