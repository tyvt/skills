---
audit_status: valid
last_checked: 2026-11-28T06:46:57+08:00
verdict_note: commonNew/houseCard.vue .house-name 为 text-overflow-ellipsis 单行省略(L319)，与中文房名提前换行修复核心一致（Project_Suzhufang 路径现已变更）。
---
# SuzhaoFang 列表间距不一致及中文房名提前换行
在 SuHousingC 中，`Project_Suzhufang.vue` 列表容器的 padding 与新房/二手房不一致，且 `houseCard.vue` 的中文名称提前换行，已在 cursor session bd5fe3c1 中修复。

## 根因
- `Project_Suzhufang.vue` 列表容器的左右 padding 为 10px，与新房/二手房中的 12px 不一致
- `houseCard.vue` 的 `.house-name` 使用 `-webkit-line-clamp:2` + `word-break:keep-all`，导致中文提前换行

## 修复摘要
- 将 `.list-wrap` 的 padding 改为 12px
- 将 `.house-name` 改为单行省略号并启用 overflow hidden

## 涉及文件
- src/components/commonNew/houseCard.vue
- src/pages_transaction/stockHouse/index.vue
- src/pages_tab/components/Project_Suzhufang.vue
- src/pages_transaction/newHouse/index.vue
- src/pages_transaction/newHouse/indexMore.vue

## 验证与归属
- 验证：提取来源 source=cursor session=bd5fe3c1-7ddd-4ce0-9f21-65bd212a15fb
- 项目：SuHousingC (zhi2-mobile-shimin)；代码基线：none

<!-- MEMORY_FIELDS
{
  "category": "tech_pattern",
  "name": "suzhufang_spacing_fix",
  "source_extraction_id": "acdba844708c44c785cf6dd486be2845",
  "version": 1,
  "memory_type": "entities"
}
-->