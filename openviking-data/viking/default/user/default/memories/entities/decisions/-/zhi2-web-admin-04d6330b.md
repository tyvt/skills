---
decision_id: -/zhi2-web-admin-04d6330b
source_repo: 门户/zhi2-web-admin
commit_sha: 04d6330b8f1ac6615fc42ce9caeebf3a7d89a4fb
created: 2026-10-30
dedup_key: 4187c16c0c892db4
---

# feat(build): 升级 Vite 8 并优化生产构建与首屏体积



- vite 8.3.5 + vite-ng-plugin-vue2，unocss 66.12.0（移除 @vitejs/plugin-vue2）
- manualChunks 置空，交给 Rollup 按动态 import 自动分包，避免重型库被拉回首屏
- 体积分析插件改为仅 report 模式（npm run report 或 REPORT=1）启用，常规构建提速
- SVG 雪碧图改为异步 chunk 加载，首屏入口 chunk 2.5MB→0.8MB
- cardData 改用 el-icon 趋势图标，移除对已删除 down.png/up.png 的 require，兼容 Vite 8 构建


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->