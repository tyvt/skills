---
audit_status: valid
last_checked: 2026-11-29T02:21:22+08:00
verdict_note: 泰兴小程序 complex-select/index.vue 命中 search-icon 与 ylzhwy.com CDN 地址，修复属实
---
# 本地缺失search-icon致小程序加载失败
泰兴小程序 complex-select 页 search-icon 指向仓库不存在的本地图片，导致加载失败。
## 问题根因
- `src/staff/pages/complex-select/index.vue` 的 `search-icon` 指向仓库不存在的 `/static/organization/search.png`。
- 本地图片缺失导致小程序加载失败。
## 解决方案
- 改为 CDN 地址 `https://www.ylzhwy.com:8081/zhi2/static-xcx/static/staff/organization/search.png`。
- 需确认 CDN 资源部署状态。
- 本机访问该 CDN 地址目前返回 404，与组织架构页使用同一资源；若图标仍不显示，需确认 CDN 已部署 `static/staff/organization/search.png` 或将图片加入 `src/static/` 使用本地资源。
## 验证与归属
- 所属项目：泰兴小程序
- 验证证据：extracted source=cursor project=泰兴小程序
- 验证证据：src=泰兴小程序/017.md
- 涉及文件：src/staff/pages/complex-select/index.vue、src/staff/components/ZsSearch/ZsSearch.vue、src/pages/staff/organization/index.vue、src/pages.json、src/components/ZsImage/ZsImage.vue、src/env/mp.js、vite.config.ts
- 来源会话ID：9d087ad1-9371-48e0-a759-a1977d0f33fa
- 代码基线：none

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "search_icon_cdn",
  "source_extraction_id": "1d73c2d6945a4b4f88a81ca174efdb92",
  "version": 2,
  "memory_type": "entities"
}
-->