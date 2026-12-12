---
decision_id: -H5-6bf81cb0-deploy_env
source_repo: 太仓一网通办H5
commit_sha: 6bf81cb045ac8382ca4ae791c8ea875bddd3c17a
created: 2026-07-21
dedup_key: deploy_env:b3ee38981801c60c
memory_type: deploy_env
---

# Update environment configuration and enhance API integration



- Added deployment path prefix and updated API base URLs in `.env` files for development, production, and testing environments.
- Removed mock API configurations and integrated a simple login feature for development.
- Enhanced Vite configuration to support dynamic proxy settings for API requests.
- Introduced new API modules for decision-making processes and election functionalities.
- Updated routing to include new views for owner decisions and elections.
- Added new images for decision-making features and improved UI components for better user experience.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->