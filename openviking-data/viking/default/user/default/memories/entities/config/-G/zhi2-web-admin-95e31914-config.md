---
decision_id: -G/zhi2-web-admin-95e31914-config
source_repo: 苏住房G/zhi2-web-admin
commit_sha: 95e31914791a1108da5479e6befba276c435f4d1
created: 2026-07-31
dedup_key: config:48cc8430aaec0460
memory_type: config
---

# refactor(publicQuery): update asset filing configuration and routing logic



- Modified the asset filing configuration to include a new `filingQuery` object for the '广告位备案' entry, enhancing query flexibility.
- Updated the routing logic in the `goAssetFiling` method to utilize the new `filingQuery` for consistent query parameters.
- Adjusted the path in the `goEmptyFiling` method to ensure correct navigation to the detail view with appropriate query parameters.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->