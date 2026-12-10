---
audit_status: valid
last_checked: 2026-11-29T17:45:55+08:00
verdict_note: 苏住房C useBoundProjects.js 含 clearProjectInfo/projectList，utils/tabBar.js 含 onTabPageShow，缓存清理描述属实
---

- 在 useBoundProjects.js 中，当已绑定小区列表接口返回空时，调用 userStore.clearProjectInfo() 清除缓存的小区信息，并保持 projectList 为模块级单例。
- 在 tabBar.js 中，新增 onTabPageShow()，在五个 tab 页面的 onShow 中统一请求已绑定小区列表并清除空缓存。


<!-- MEMORY_FIELDS
{
  "user": "user",
  "topic": "tab_cache_clear",
  "source_extraction_id": "3cc773466ea64436bc5bf0e2a554a53c",
  "version": 1,
  "memory_type": "preferences"
}
-->