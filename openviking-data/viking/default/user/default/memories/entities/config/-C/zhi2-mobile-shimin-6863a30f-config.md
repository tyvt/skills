---
decision_id: -C/zhi2-mobile-shimin-6863a30f-config
source_repo: 苏住房C/zhi2-mobile-shimin
commit_sha: 6863a30fa0a3cb8a64bc7567cc880ef01c8d615d
created: 2026-10-10
dedup_key: config:89b23e89b841c9ed
memory_type: config
---

# feat: enhance automatic robot integration and improve component structure



- Added HomeRobotFloater component for a floating robot interface on the home page.
- Integrated WechatPhoneAuthPopup for phone number authorization within the robot's functionality.
- Updated useWechatPhoneLogin hook to support callback after login.
- Refactored home.vue to include the new robot component and handle its interactions.
- Introduced utility functions for navigating to the automatic robot page.
- Added new images for the robot interface and updated static paths accordingly.
- Enhanced existing components for better layout and responsiveness.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->