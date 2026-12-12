---
decision_id: -/zhi2-web-admin-3ac5cece-config
source_repo: 门户/zhi2-web-admin
commit_sha: 3ac5cecea7bb831ef2a27ffa9476ed7a8db3d7be
created: 2026-10-21
dedup_key: config:aef1c20abc3d2273
memory_type: config
---

# feat(suzhouDao): integrate SuzhouDao QR login functionality and enhance user experience



- Added new components for SuzhouDao QR login, including dialogs for QR code display and authorization success/failure messages.
- Implemented API calls for fetching QR login parameters and polling for login status.
- Updated the login view to include a new login option for SuzhouDao, enhancing the authentication methods available to users.
- Introduced a new PDF asset for the 2016 commercial housing sales contract, improving document accessibility within the portal.
- Enhanced routing to accommodate new SuzhouDao authentication callbacks and success pages.
- Updated E2E tests to validate the new PDF retrieval functionality and ensure seamless user experience during the login process.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->