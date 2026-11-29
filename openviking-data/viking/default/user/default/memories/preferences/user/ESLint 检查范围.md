---
audit_status: valid
last_checked: 2026-11-29T20:23:13+08:00
verdict_note: 合理工程偏好（增量 ESLint），无幻觉/测试垃圾/隐私违规，不涉及可证伪的代码事实断言。
---
- ESLint 应仅检查更改的文件，而非扫描整个项目 (`src/**/*.{vue,js}` ~3506 项)，以判断诸如 index-new.vue 中的特定更改
- 应用于 portal 项目 (zhi2-web-admin) 的实践

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->