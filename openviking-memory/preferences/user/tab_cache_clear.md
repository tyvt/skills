---
audit_status: valid
last_checked: 2026-11-29T17:45:55+08:00
verdict_note: 苏住房C useBoundProjects.js 含 clearProjectInfo/projectList，utils/tabBar.js 含 onTabPageShow，缓存清理描述属实
---
- In useBoundProjects.js, when the bound community list API returns empty, call userStore.clearProjectInfo() to clear the cached community info and keep projectList as a module-level singleton.
- In tabBar.js, add onTabPageShow() that on each of the five tab pages' onShow uniformly requests the bound community list and clears the empty cache.

<!-- MEMORY_FIELDS
{
  "user": "user",
  "topic": "tab_cache_clear",
  "source_extraction_id": "3cc773466ea64436bc5bf0e2a554a53c",
  "version": 1,
  "memory_type": "preferences"
}
-->