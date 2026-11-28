---
audit_status: valid
last_checked: 2026-11-29T02:46:49+08:00
verdict_note: 苏住房C/zhi2-mobile-shimin的src/pages/commonNew/bottomBtn.vue存在，新房详情底部共享组件关联描述与现状一致。
---
# 新房详情底部穿屏关联bottomBtn组件
新房详情主页面底部固定栏共享组件的技术关联关系。

## Key Files
- 主页面：src/pages_transaction/newHouse/detail.vue
- 底部固定栏共享组件：src/pages/commonNew/bottomBtn.vue
- 地图找房入口：houseMap.vue 与 NewHouse.vue

## Related Components
- src/pages_transaction/newHouse/components/houseTypeCard.vue
- src/pages/commonNew/swiperComponent.vue
- src/pages_transaction/newHouse/houseTypeDetail.vue
- src/pages/collect/components/collectBtn.vue

## Verification
- 验证证据：苏住房C/042.md
- 来源会话ID：067afb84-7618-476c-a86e-f6d62928652f
- 代码基线：none

## 验证与归属
- 所属项目：苏住房C
- 验证证据：extracted source=cursor project=苏住房C

<!-- MEMORY_FIELDS
{
  "category": "苏住房C技术",
  "name": "newhouse_detail_bottombtn",
  "source_extraction_id": "1198c13d69754632813bd8ca344722ae",
  "version": 1,
  "memory_type": "entities"
}
-->