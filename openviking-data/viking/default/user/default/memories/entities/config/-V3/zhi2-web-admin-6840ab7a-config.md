---
decision_id: -V3/zhi2-web-admin-6840ab7a-config
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 6840ab7a1aff5a7a917a8a82a2cfed161cf2770b
created: 2026-10-09
dedup_key: config:9583150bdc1cbf60
memory_type: config
---

# feat(vite): enhance version generation and improve chunk management



- Introduced a safeGit function to handle Git command execution gracefully, ensuring version.json generation does not block the build process when Git is unavailable.
- Updated version.json with the latest build time, Git hash, and branch information.
- Refactored manualChunks configuration in Vite to avoid unnecessary chunk declarations, optimizing the build process and reducing initial load size.
- Improved HeadTitle component rendering logic and adjusted styles for better layout consistency.
- Added cleanup logic in various components to dispose of chart instances on destruction, preventing memory leaks.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->