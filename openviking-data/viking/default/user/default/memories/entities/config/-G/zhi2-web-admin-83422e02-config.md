---
decision_id: -G/zhi2-web-admin-83422e02-config
source_repo: 苏住房G/zhi2-web-admin
commit_sha: 83422e02e74353569a9a067c204f9b75bfce6e38
created: 2026-10-29
dedup_key: config:2561bc1b74578bac
memory_type: config
---

# test(flood): 新增防汛各菜单 E2E 浏览级录像脚本与本地联调配置



- 新增 e2e-flood-menus-video.cjs：覆盖事件预警/预警变更/预案/物业/街道/区/市预防/巡查/汛后检查/应急救援菜单浏览级录像
- 保留 e2e-flood.cjs / e2e-flood-crud(.video).cjs 防汛 CRUD 脚本
- App.vue：开发模式关闭 driver.js 新手引导，避免遮罩拦截自动化
- vite.config.js：本地直连后端时支持保留 /api 前缀并注入 zhi-project-id 头
- docs/flood/common-errors.md：补充本轮 E2E 联调发现（网关 delete 改写、引导遮罩等）

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->