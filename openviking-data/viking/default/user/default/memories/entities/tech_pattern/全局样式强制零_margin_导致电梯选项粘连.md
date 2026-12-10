---
audit_status: valid
last_checked: 2026-11-28T02:32:16+08:00
verdict_note: 苏住房系 uni.scss 存在 .checklist-box margin-right-0!important，step1.vue 存在 margin-right-32rpx 覆盖，描述属实。
---
# 全局样式强制零 margin 导致电梯选项粘连
在 SuHousingC 中，全局 `uni.scss` 强制 `.checklist-box` 零 margin，导致 `step1.vue` 的电梯选项没有间距，已在 cursor session f19a79a2 中修复。

## 根因
- 全局 `uni.scss` 将 `.checklist-box` 设置为 `margin-right:0 !important`
- 小程序中的 `gap:32rpx` 无效，导致 `step1.vue` 的电梯选项没有间距

## 修复摘要
- 在 `step1.vue` 中为非最后一项添加 `margin-right:32rpx !important`

## 涉及文件
- src/pages_guard/guardApply/components/step1.vue
- src/pages_guard/guardApply/index.vue
- src/pages_guard/guardApply/components/step2.vue
- src/pages_guard/housingInformation/index.vue
- src/styles/radio.scss
- src/uni.scss
- src/pages_owner/authentication/components/PropertyAdd.vue
- src/pages_transaction/buyHouse/index.vue

## 验证与归属
- 验证：提取来源 source=cursor session=f19a79a2-7549-477c-9068-dfc6f1414d26
- 项目：SuHousingC (zhi2-mobile-shimin)；代码基线：none

<!-- MEMORY_FIELDS
{
  "category": "tech_pattern",
  "name": "checklist_spacing_fix",
  "source_extraction_id": "acdba844708c44c785cf6dd486be2845",
  "version": 1,
  "memory_type": "entities"
}
-->