---
audit_status: valid
last_checked: 2026-11-28T14:43:05+08:00
verdict_note: 苏住房C pages_guard/index/index.vue 精确命中，统计条对齐修复描述与文件一致。
---
# 因 white-bg icon 布局错误导致的 Cloud guard 统计条错位
在 SuHousingC 中，`pages_guard/index/index.vue` 的统计条右侧因 white-bg icon 布局错误而错位，已在 cursor session 20dc5c80 中修复。

## 根因
- 按设计将用户信息移入蓝色 header 后，统计条右侧色块错位由 `white-bg` + `icon_tip_bg.png` 布局错误导致
- 头像依赖分包静态资源 `pages_guard/static/images/default-avatar-gary.png`，该资源必须存在

## 修复摘要
- 用简单文本替换错位的色块
- 确保头像静态资源存在

## 涉及文件
- src/pages_guard/index/index.vue
- src/pages_guard/index/components/guard-info-card.vue
- src/components/ZsImage/ZsImage.vue
- src/utils/index.js

## 验证与归属
- 验证：提取来源 source=cursor session=20dc5c80-9b0a-48c5-8cb6-1378ef6459c6
- 项目：SuHousingC (zhi2-mobile-shimin)；代码基线：none

<!-- MEMORY_FIELDS
{
  "category": "su_housing_c_tech",
  "name": "guard_stat_fix",
  "source_extraction_id": "acdba844708c44c785cf6dd486be2845",
  "version": 1,
  "memory_type": "entities"
}
-->