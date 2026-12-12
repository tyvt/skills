---
decision_id: -H5/zhi2-mobile-admin-h5-c-unlimited-1deeae99-config
source_repo: 无锡市区小程序嵌入H5/zhi2-mobile-admin-h5-c-unlimited
commit_sha: 1deeae9907a0306054c6aba51279600b97b60ab0
created: 2026-09-29
dedup_key: config:4fb1fbad1e55b61b
memory_type: config
---

# feat(qaOAuth): add OAuth2 redirect URI for intelligent Q&A



- Introduced a new environment variable for the OAuth2 redirect URI specific to the intelligent Q&A feature in both development and production environments.
- Updated the qaOAuth utility to utilize the new redirect URI, enhancing the authorization flow for the intelligent Q&A page.

This change improves the integration of the intelligent Q&A feature by ensuring proper redirection during the OAuth2 authorization process.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->