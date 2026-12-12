---
decision_id: -C/zhi2-mobile-shimin-d9828391-config
source_repo: 苏住房C/zhi2-mobile-shimin
commit_sha: d98283910cc7a5fdf4d21253e68ef37ef2db8bd1
created: 2026-07-15
dedup_key: config:38381e2de10f388c
memory_type: config
---

# refactor: Improve API request handling and enhance message component layout



- Updated articleProblemPage to ensure status is included in params correctly.
- Refactored getFiles function to improve payload structure and URL encoding for API requests.
- Enhanced getAppendixUploadParam to clarify headers and params structure.
- Modified gateway.js to standardize backend and gateway interface methods in request interceptors.
- Improved logApiRequest function to include gateway interface method in logs.
- Adjusted My_Suzhufang.vue to load unread messages with a specific readFlag.
- Refined message.vue layout for better user experience and responsiveness.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->