---
decision_id: -H5/zhi2-mobile-admin-h5-c-unlimited-e3b3ece8-config
source_repo: 无锡市区小程序嵌入H5/zhi2-mobile-admin-h5-c-unlimited
commit_sha: e3b3ece81f8b25fa870901f66b5bc468281520d4
created: 2026-08-04
dedup_key: config:e9a03ee037884584
memory_type: config
---

# feat: Integrate Tencent Map API with proxy support and enhanced signature handling



- Added a new environment variable for Tencent Map API proxy configuration in production.
- Implemented a proxy route in Vite configuration to facilitate seamless API requests.
- Enhanced utility functions to support signature generation for secure API calls.
- Refactored map key handling to include a secret key for improved security during requests.
- Updated the place search functionality to utilize the new proxy and signature methods, ensuring compatibility with H5 environments.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->