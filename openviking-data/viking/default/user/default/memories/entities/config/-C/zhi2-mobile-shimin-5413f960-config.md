---
decision_id: -C/zhi2-mobile-shimin-5413f960-config
source_repo: 苏住房C/zhi2-mobile-shimin
commit_sha: 5413f960431973364d82e99b85c4fe2deff5c46e
created: 2026-09-07
dedup_key: config:ae368bb8f1764c1c
memory_type: config
---

# refactor: update WechatPhoneAuthPopup component and image handling



- Replaced the phone icon image with a new ZsImage component for better handling and fallback support.
- Moved the phone-auth-icon.png to a new static path and updated references accordingly.
- Added warn.png to the main static paths for fallback scenarios.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->