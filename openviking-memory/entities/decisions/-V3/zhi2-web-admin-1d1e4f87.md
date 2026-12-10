---
decision_id: -V3/zhi2-web-admin-1d1e4f87
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 1d1e4f87915a41e74b1a86e31d15b6ac75caea04
created: 2026-10-30
dedup_key: dc69e9449afe698b
---

# feat(build): 升级 Vite 8 并优化生产构建与首屏体积



- vite 8.3.5 + vite-ng-plugin-vue2，unocss 66.12.0

- 体积分析插件改为仅 report 模式启用，常规生产构建提速约 50%

- SVG 雪碧图改为异步 chunk 加载，首屏入口 chunk 2.5MB→0.8MB（gzip 774KB→168KB）

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->