# 摘要
在 2026-12-10，用户要求新迁移的趋势大屏左上角 logo 从系统配置读取，并展示得与原来的大屏（React 设计稿 / standalone）完全一样；当前证据显示 MarketHeader.vue 的 sysLogo 已读取 platformConfig.sysLogo，容器仍为 w-8 h-8 且缺少 rounded-md、bg-white/12、border border-white/20、shadow-inner，需要对齐为 w-9 h-9 并保留 w-5 h-5 兜底图标。
# 2026-12-10 (Thursday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi2-web-admin-h5-g-unlimited]**: ...title: 趋势大屏 logo 展示对齐设计稿
---

# 趋势大屏 logo 展示对齐设计稿

## 一、前因后果
新迁移的趋势大屏左上角 logo 展示样式与「原来的大屏」（React 设计稿 / standalone）不一致：容器缺圆角、描边、半透明背景与内阴影，尺寸为 w-8 而非 w-9。用户要求 logo 从系统配置读取（现状已满足）且展示与原大屏完全一样。

## 二、现状与证据
- `zhi2-web-admin/src/views/property/marketMonitor/components/MarketHeader.vue:11` 容器 `w-8 h-8 flex items-center justify-center shrink-0 overflow-hidden`，缺 `rounded-md bg-white/12 border border-white/20 shadow-inner`。
- `MarketHeader.vue:12-17` img `w-full h-full object-contain` + `resolvePublicAssetUrl(sysLogo)`；`:18-33` 兜底 svg `w-5 h-5 text-white` viewBox `0 0 28 28`，与设计稿兜底一致。
- `MarketHeader.vue:168-191` computed `sysLogo` 读 `platformConfig.sysLogo`、`onLogoError` 兜底、mounted 补配置请求 —— 配置读取已满足，不动。
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi2-web-admin-h5-g-unlimited]**: 已读取交接文档（hop3）与 reviewed 计划文件，确认状态：第4节未完成项非空、hop=3 < 10 → 链路继续。先回报接到的目标与待办。

**目标（原始，逐字）**：「新做的这个大屏的logo改为和原来的大屏一样，从系统配置里面读取，展示也改成完全一样」。验收＝新趋势大屏左上角 logo 与 React 设计稿展示完全一致（w-9 h-9 圆角/描边/半透明背景/内阴影容器 + w-5 h-5 兜底 + 保留 sysLogo 配置读取）。

**待办（第4节，按优先级）**：
1. **[先做]** 一次 `ask_user_question` 完成计划人工确认 → 回填 `approved_sha256`、`status: approved`、`human_confirmed: true`。
2. 改 `MarketHeader.vue:11` 容器 class（去 `overflow-hidden`，补圆角描边阴影），其余行不动。
3. 重跑 `npm run build`（基线已 PASS，exit=0）。
4. 前端验证门：部署面板查地址 → agent-browser 1920×1080 截图 → 自检 → present+内嵌 → 用户确认 → 才提交。
5. 提交推送 + 产物清零。

**不重跑**：plan_reviewer 已过审（pass/95）、基线 build 已 PASS、歧义已定夺（保留配置读取）、前 3 跳取证均已采信。文档与我的上下文一致，无冲突。

现在执行待办第 1 项——计划人工确认（前端提交方式按验证门延后，不并入本问）：


<!-- MEMORY_FIELDS
{
  "event_name": "趋势大屏logo展示对齐要求",
  "goal": "对齐logo展示",
  "summary": "在 2026-12-10，用户要求新迁移的趋势大屏左上角 logo 从系统配置读取，并展示得与原来的大屏（React 设计稿 / standalone）完全一样；当前证据显示 MarketHeader.vue 的 sysLogo 已读取 platformConfig.sysLogo，容器仍为 w-8 h-8 且缺少 rounded-md、bg-white/12、border border-white/20、shadow-inner，需要对齐为 w-9 h-9 并保留 w-5 h-5 兜底图标。",
  "ranges": "1-6",
  "source_extraction_id": "ac29c09004824076bee3addd1af00f3c",
  "version": 1,
  "memory_type": "events"
}
-->