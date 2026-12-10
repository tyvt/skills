# 摘要
定位到「原来的大屏」设计参照物：附件 market-monitor.v2.html（苏州市房地产市场数据分析平台 React 设计稿，新大屏按其移植）与仓内 D:\repository\门户\market-monitor.standalone.html，两者 header logo 容器完全一致：w-9 h-9 rounded-md bg-white/12 border border-white/20 flex items-center justify-center shrink-0 shadow-inner 内 svg viewBox 0 0 28 28、class w-5 h-5 text-white（静态内联 house svg，不读配置）。已排除 property/largeScreen、property/dashboard、dataStatistics、transaction/screen 及 V3 仓 largeScreen/dashboard（仅 Navbar.vue:316 读 sysLogo，属管理端顶栏非大屏）。hop1 的阻塞项（未确认参照物读取来源与展示样式证据）由此解除。
# 2026-12-10 (Thursday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi2-web-admin-h5-g-unlimited]**: ...3. **本跳定位到设计参照物**（hop1 未完成的阻塞项已解）：参考 HTML `C:\Users\Administrator\.dsh\attachments\v1\files\21\21af34a1090dd8195e40c0130b83d0a0e70aa5c57181f5f44ad72b9027a40f36\market-monitor.v2.html`（即「苏州市房地产市场数据分析平台」React 设计稿，新大屏即按其移植）与仓内 `D:\repository\门户\market-monitor.standalone.html`，两者 header logo 容器**完全一致**：
   `<div class="w-9 h-9 rounded-md bg-white/12 border border-white/20 flex items-center justify-center shrink-0 shadow-inner">` 内 `<svg viewBox="0 0 28 28" class="w-5 h-5 text-white">`（静态内联 house svg，非配置读取）。
   - 证据来源：agent-browser 打开参考 HTML 后 `eval` 取其 svg 父容器 outerHTML；standalone 用 pwsh `IndexOf('0 0 28 28')`+`Substring` 抽到同一 `staticClass`。...
...
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi2-web-admin-h5-g-unlimited]**: ...即当前「展示完全一样」被破坏。
   - `bdc2c70dd` 最早加入「页头 logo 读取平台配置 sysLogo」。
5. 排除项：`property/largeScreen`、`property/dashboard`、`dataStatistics`、`transaction/screen` 均无 `sysLogo`/logo 配置读取；V3 仓 `苏州市房地产监测V3` 的 largeScreen/dashboard 也无配置 logo（仅其 Navbar.vue:316 读 sysLogo，属管理端顶栏非大屏）。故「原来的大屏」= 上述 React 设计稿/standalone（苏州市房地产市场数据分析平台）。...
...
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi2-web-admin-h5-g-unlimited]**: ...- 参照设计稿：`...\market-monitor.v2.html`（header logo 容器 `w-9 h-9 rounded-md bg-white/12 border border-white/20 ... shadow-inner`，svg `w-5 h-5 text-white`）；`D:\repository\门户\market-monitor.standalone.html`（同款 `staticClass`）。...


<!-- MEMORY_FIELDS
{
  "event_name": "大屏logo设计参照物定位",
  "goal": "定位设计参照物",
  "summary": "定位到「原来的大屏」设计参照物：附件 market-monitor.v2.html（苏州市房地产市场数据分析平台 React 设计稿，新大屏按其移植）与仓内 D:\\repository\\门户\\market-monitor.standalone.html，两者 header logo 容器完全一致：w-9 h-9 rounded-md bg-white/12 border border-white/20 flex items-center justify-center shrink-0 shadow-inner 内 svg viewBox 0 0 28 28、class w-5 h-5 text-white（静态内联 house svg，不读配置）。已排除 property/largeScreen、property/dashboard、dataStatistics、transaction/screen 及 V3 仓 largeScreen/dashboard（仅 Navbar.vue:316 读 sysLogo，属管理端顶栏非大屏）。hop1 的阻塞项（未确认参照物读取来源与展示样式证据）由此解除。",
  "ranges": "42-45,48-49,60-61",
  "source_extraction_id": "1d86cd60d41c4579bdd765abd47611f2",
  "version": 1,
  "memory_type": "events"
}
-->