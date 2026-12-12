---
decision_id: -H5/zhi2-mobile-admin-h5-c-unlimited-6192125d-config
source_repo: 无锡市区小程序嵌入H5/zhi2-mobile-admin-h5-c-unlimited
commit_sha: 6192125d3e21e9b99e4f7ea672767dafab6e9090
created: 2026-09-10
dedup_key: config:39011fe2dbc43edf
memory_type: config
---

# feat(webView): enhance web view functionality with load event handling



- Added an @load event listener to the web-view component to handle URL changes.
- Implemented logic to detect if the current URL is a return URL to the portal home and exit the web view accordingly.
- Introduced new utility functions for checking return URLs and navigating back to the portal home.

This commit improves user navigation by ensuring a seamless transition back to the portal home when appropriate.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->