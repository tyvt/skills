# 摘要
定位到新趋势大屏 logo 组件为 zhi2-web-admin/src/views/property/marketMonitor/components/MarketHeader.vue（:11-33 展示容器 w-8 h-8 flex items-center justify-center shrink-0 overflow-hidden，img w-full h-full object-contain，兜底 svg w-5 h-5 text-white、viewBox 0 0 28 28；:168-191 computed sysLogo 取 platformConfig.sysLogo、onLogoError 兜底、mounted 补配置请求，使用 resolvePublicAssetUrl），当前已从系统配置读取。
# 2026-12-10 (Thursday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi2-web-admin-h5-g-unlimited]**: ...**本需求两跳均未改动任何项目文件**。
2. 新趋势大屏 logo 现状确认：`zhi2-web-admin/src/views/property/marketMonitor/components/MarketHeader.vue:11-33` 容器 `w-8 h-8 flex items-center justify-center shrink-0 overflow-hidden`，img `w-full h-full object-contain`，兜底 svg `w-5 h-5 text-white`（viewBox `0 0 28 28`）；`:168-191` computed `sysLogo` 取 `platformConfig.sysLogo`、`onLogoError` 兜底、mounted 补配置请求。**已在读系统配置**。...
...
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi2-web-admin-h5-g-unlimited]**: ## 文件锚点
- 待改：`zhi2-web-admin/src/views/property/marketMonitor/components/MarketHeader.vue:11-33`（logo 容器 class）、`:14`（resolvePublicAssetUrl，按定夺可能不动）、`:168-191`（sysLogo/onLogoError，预计不动）。...


<!-- MEMORY_FIELDS
{
  "event_name": "大屏logo组件定位",
  "goal": "定位logo组件",
  "summary": "定位到新趋势大屏 logo 组件为 zhi2-web-admin/src/views/property/marketMonitor/components/MarketHeader.vue（:11-33 展示容器 w-8 h-8 flex items-center justify-center shrink-0 overflow-hidden，img w-full h-full object-contain，兜底 svg w-5 h-5 text-white、viewBox 0 0 28 28；:168-191 computed sysLogo 取 platformConfig.sysLogo、onLogoError 兜底、mounted 补配置请求，使用 resolvePublicAssetUrl），当前已从系统配置读取。",
  "ranges": "39-41,59",
  "source_extraction_id": "1d86cd60d41c4579bdd765abd47611f2",
  "version": 1,
  "memory_type": "events"
}
-->