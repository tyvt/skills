# 摘要
Git 历史取证：bdc2c70dd 最早加入页头 logo 读取平台配置 sysLogo；4d26b3b18 对齐设计稿时设容器为 w-8 h-8 rounded-md flex items-center justify-center shrink-0 shadow-inner overflow-hidden bg-white/10 border border-white/20 并用 resolveServerAssetUrl(sysLogo)；794cc07ab 将这些全部去掉改为现状 w-8 h-8 flex ... overflow-hidden + resolvePublicAssetUrl，当前「展示完全一样」被破坏。
# 2026-12-10 (Thursday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi2-web-admin-h5-g-unlimited]**: ...4. Git 历史取证（新大屏 logo 容器被改动的来龙去脉）：
   - `4d26b3b18`（对齐设计稿）曾把容器设为 `w-8 h-8 rounded-md flex items-center justify-center shrink-0 shadow-inner overflow-hidden bg-white/10 border border-white/20`，用 `resolveServerAssetUrl(sysLogo)`。
   - `794cc07ab`（大屏顶栏背景改V3天际线图并logo读sysLogo）把这些**全部去掉**，改成现状 `w-8 h-8 flex ... overflow-hidden` + `resolvePublicAssetUrl`。即当前「展示完全一样」被破坏。
   - `bdc2c70dd` 最早加入「页头 logo 读取平台配置 sysLogo」。
5. 排除项：`property/largeScreen`、`property/dashboard`、`dataStatistics`、`transaction/screen` 均无 `sysLogo`/logo 配置读取；...


<!-- MEMORY_FIELDS
{
  "event_name": "大屏logo展示样式历史取证",
  "goal": "取证样式变更",
  "summary": "Git 历史取证：bdc2c70dd 最早加入页头 logo 读取平台配置 sysLogo；4d26b3b18 对齐设计稿时设容器为 w-8 h-8 rounded-md flex items-center justify-center shrink-0 shadow-inner overflow-hidden bg-white/10 border border-white/20 并用 resolveServerAssetUrl(sysLogo)；794cc07ab 将这些全部去掉改为现状 w-8 h-8 flex ... overflow-hidden + resolvePublicAssetUrl，当前「展示完全一样」被破坏。",
  "ranges": "46-48",
  "source_extraction_id": "1d86cd60d41c4579bdd765abd47611f2",
  "version": 1,
  "memory_type": "events"
}
-->