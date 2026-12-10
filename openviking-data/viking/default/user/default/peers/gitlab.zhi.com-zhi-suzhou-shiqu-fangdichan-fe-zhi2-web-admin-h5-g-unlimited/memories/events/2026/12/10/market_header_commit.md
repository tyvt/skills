# 摘要
Commit 794cc07abc2fbba0a0f7f16e110de3e4f4bead7a by ty <example@example.com> on 2026-12-01 14:05:54 +0800, titled "style(marketMonitor): 大屏顶栏背景改V3天际线图并logo读sysLogo", changed src/views/property/marketMonitor/components/MarketHeader.vue. The big-screen top bar background stopped reading platformConfig.menuBackgroundColor and was hardcoded to `linear-gradient(rgba(25, 90, 150, 0.74), rgba(25, 90, 150, 0.74)), url(/assets/images/navbar-bg.png) left center / 100% auto no-repeat, #0b2a4a`, described as the Suzhou real estate monitoring V3 skyline image from 禅道3004 with a blue translucent overlay and solid-color fallback. The logo still reads platformConfig.sysLogo, but URL resolution switched from resolveServerAssetUrl to resolvePublicAssetUrl imported from '@/utils/resolveServerAssetUrl.js', and the logo wrapper removed its rounded white translucent border styling.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi2-web-admin-h5-g-unlimited]**: === 794cc07ab MarketHeader diff ===
commit 794cc07abc2fbba0a0f7f16e110de3e4f4bead7a
Author: ty <example@example.com>
Date:   Tue Dec 1 14:05:54 2026 +0800

    style(marketMonitor): 大屏顶栏背景改V3天际线图并logo读sysLogo

diff --git a/src/views/property/marketMonitor/components/MarketHeader.vue b/src/views/property/marketMonitor/components/MarketHeader.vue
index abdc19a18..439f966b6 100644
--- a/src/views/property/marketMonitor/components/MarketHeader.vue
+++ b/src/views/property/marketMonitor/components/MarketHeader.vue
@@ -8,10 +8,10 @@
       <!-- Brand Identity -->
       <div class="flex items-center justify-between w-full xl:w-auto gap-3">
         <div class="flex items-center gap-3 min-w-0">
-          <div class="w-8 h-8 rounded-md flex items-center justify-center shrink-0 shadow-inner overflow-hidden bg-white/10 border border-white/20">
+          <div class="w-8 h-8 flex items-center justify-center shrink-0 overflow-hidden">
             <img
               v-if="sysLogo"
-              :src="resolveServerAssetUrl(sysLogo)"
+              :src="resolvePublicAssetUrl(sysLogo)"
               class="w-full h-full object-contain"
               alt=""
               @error="onLogoError"/>
@@ -112,7 +112,7 @@
 <script>
 import LucideIcon from './LucideIcon.vue'
 import { mapState } from 'vuex'
-import { resolveServerAssetUrl } from '@/utils/resolveServerAssetUrl.js'
+import { resolvePublicAssetUrl } from '@/utils/resolveServerAssetUrl.js'
 import { DISTRICT_OPTIONS, AVAILABLE_STAT_MONTHS } from '../assets/data.js'

 const WEEKDAYS = ['星期日', '星期一', '星期二', '星期三', '星期四', '星期五', '星期六']
@@ -148,13 +148,10 @@ export default {
     ...mapState({
       platformConfig: (state) => state.app.platformConfig
     }),
-    // 大屏导航栏背景与管理端顶栏同源：读取 platformConfig.menuBackgroundColor。
-    // 该字段虽名为 color，实为完整 CSS background 简写；仅当配置含 url( 背景图时覆盖，
-    // 纯色（如 dev 的 #052C50）/空值/undefined 一律返回 {}，保留原主题渐变，避免首屏报错。
+    // 大屏顶栏背景写死为苏州房地产监测V3同款天际线图（禅道3004），不再读 platformConfig.menuBackgroundColor；
+    // 蓝色半透明遮罩 + 图（cover/left bottom）保证白色文字可读，纯色兜底防破图。logo 仍读 platformConfig.sysLogo。
     headerBackgroundStyle() {
-      const bg = this.platformConfig && this.platformConfig.menuBackgroundColor
-      if (!bg || typeof bg !== 'string' || !/\burl\s*\(/i.test(bg)) return {}
-      return { background: bg }
+      return { background: 'linear-gradient(rgba(25, 90, 150, 0.74), rgba(25, 90, 150, 0.74)), url(/assets/images/navbar-bg.png) left center / 100% auto no-repeat, #0b2a4a' }
     },
     // 左上角 logo 从平台配置 sysLogo 读取；未配置或图片加载失败时回退原静态图标
     sysLogo() {
@@ -163,7 +160,7 @@ export default {
     }
   },
   methods: {
-    resolveServerAssetUrl,
+    resolvePublicAssetUrl,
     onLogoError() {
       // 配置的 sysLogo 地址不可用（404/跨域等）时回退静态图标，避免露出破图
       if (!this.logoFailed) this.

[...]

ate-900 [&>option]:text-white"
-          >
+            class="bg-transparent text-white font-semibold focus:outline-none cursor-pointer [&>option]:bg-slate-900 [&>option]:text-white">...


<!-- MEMORY_FIELDS
{
  "event_name": "market_header_commit",
  "goal": "Record V3 header change",
  "summary": "Commit 794cc07abc2fbba0a0f7f16e110de3e4f4bead7a by ty <example@example.com> on 2026-12-01 14:05:54 +0800, titled \"style(marketMonitor): 大屏顶栏背景改V3天际线图并logo读sysLogo\", changed src/views/property/marketMonitor/components/MarketHeader.vue. The big-screen top bar background stopped reading platformConfig.menuBackgroundColor and was hardcoded to `linear-gradient(rgba(25, 90, 150, 0.74), rgba(25, 90, 150, 0.74)), url(/assets/images/navbar-bg.png) left center / 100% auto no-repeat, #0b2a4a`, described as the Suzhou real estate monitoring V3 skyline image from 禅道3004 with a blue translucent overlay and solid-color fallback. The logo still reads platformConfig.sysLogo, but URL resolution switched from resolveServerAssetUrl to resolvePublicAssetUrl imported from '@/utils/resolveServerAssetUrl.js', and the logo wrapper removed its rounded white translucent border styling.",
  "ranges": "0-22",
  "source_extraction_id": "b09cdb0b1f404a69a669f0989805d502",
  "version": 1,
  "memory_type": "events"
}
-->