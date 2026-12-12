---
decision_id: -G/zhi2-web-admin-540a1f44-config
source_repo: 无锡市区G/zhi2-web-admin
commit_sha: 540a1f443b756149f8e3a59617be3082fd642556
created: 2026-06-17
dedup_key: config:b1d7f831ea9b8be4
memory_type: config
---

# Update package dependencies and implement SVG sprite generation script



- Added new dependencies: glob, node-html-parser, and svgo to enhance SVG processing capabilities.
- Updated Vite configuration to reference the new SVG sprite generation script located in the scripts directory.
- Introduced a new script for generating SVG sprites from files in the specified directory, optimizing SVGs and creating a single sprite file.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->