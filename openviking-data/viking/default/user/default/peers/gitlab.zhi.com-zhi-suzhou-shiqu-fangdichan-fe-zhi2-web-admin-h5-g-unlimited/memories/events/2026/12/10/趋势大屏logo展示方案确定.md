# 摘要
已定夺设计稿静态 svg 不读配置与用户要求从系统配置读取之间的歧义：保留 sysLogo/platformConfig.sysLogo 配置读取，只把 MarketHeader.vue:11 容器 class 恢复为 w-9 h-9 rounded-md bg-white/12 border border-white/20 flex items-center justify-center shrink-0 shadow-inner，并去掉 overflow-hidden；MarketHeader.vue:12-33 与 :168-191 不动。
# 2026-12-10 (Thursday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi2-web-admin-h5-g-unlimited]**: ...html` header logo 容器 `w-9 h-9 rounded-md bg-white/12 border border-white/20 flex items-center justify-center shrink-0 shadow-inner`，内 svg `w-5 h-5 text-white` viewBox `0 0 28 28`（静态内联，不读配置）。
3. 当前代码确认：`zhi2-web-admin/src/views/property/marketMonitor/components/MarketHeader.vue:11` 容器 `w-8 h-8 flex items-center justify-center shrink-0 overflow-hidden`（缺圆角/描边/背景/阴影）；`:12-17` img `w-full h-full object-contain` + `resolvePublicAssetUrl(sysLogo)`；`:18-33` 兜底 svg `w-5 h-5 text-white`；`:168-191` computed sysLogo 读 `platformConfig.sysLogo` + onLogoError + mounted 补配置请求——配置读取已满足，不动。
4. 歧义已按代码定夺：设计稿静态 svg 不读配置，但用户明确要求「从系统配置里面读取」→ 保留 sysLogo 读取，仅恢复容器 CSS 类使展示一致（不再重复问歧义本身）。...
...
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi2-web-admin-h5-g-unlimited]**: ...2. 改 `MarketHeader.vue:11` 容器 class 为 `w-9 h-9 rounded-md bg-white/12 border border-white/20 flex items-center justify-center shrink-0 shadow-inner`（去掉 `overflow-hidden`）；...


<!-- MEMORY_FIELDS
{
  "event_name": "趋势大屏logo展示方案确定",
  "goal": "确定展示方案",
  "summary": "已定夺设计稿静态 svg 不读配置与用户要求从系统配置读取之间的歧义：保留 sysLogo/platformConfig.sysLogo 配置读取，只把 MarketHeader.vue:11 容器 class 恢复为 w-9 h-9 rounded-md bg-white/12 border border-white/20 flex items-center justify-center shrink-0 shadow-inner，并去掉 overflow-hidden；MarketHeader.vue:12-33 与 :168-191 不动。",
  "ranges": "33-36,42",
  "source_extraction_id": "01a4aa0764a040e0886d6ab2105fb8b8",
  "version": 1,
  "memory_type": "events"
}
-->