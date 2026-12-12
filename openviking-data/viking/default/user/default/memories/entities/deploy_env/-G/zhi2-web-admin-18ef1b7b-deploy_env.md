---
decision_id: -G/zhi2-web-admin-18ef1b7b-deploy_env
source_repo: 苏住房G/zhi2-web-admin
commit_sha: 18ef1b7b3aef38adb742c453666b968bc486e096
created: 2026-11-13
dedup_key: deploy_env:0693674b1ed8d5d0
memory_type: deploy_env
---

# refactor(api): implement redirectToLogin and redirectToAppRoot functions for improved navigation handling



- Added redirectToLogin function to handle login redirection while preserving sub-paths.
- Introduced redirectToAppRoot function to ensure proper navigation back to the deployment root, avoiding issues with pathname remnants after login/logout.
- Updated relevant components to utilize these new functions for consistent behavior across the application.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->