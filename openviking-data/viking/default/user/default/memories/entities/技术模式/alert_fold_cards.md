---
audit_status: valid
last_checked: 2026-11-29T15:19:39+08:00
verdict_note: 产品2.0命中 benefit/alert、返回顶部、统计卡片，告警折叠卡片实现属实。
---
# 告警详情：可折叠块与统计卡片
实现告警详情页，带返回顶部、三个可展开块、五个统计卡片和详情表格。

## 描述
- 主文件: `zhi2-web-admin/src/views/benefit/alert/index.vue`
- 遵循设计：返回顶部、三个可折叠块、五个统计卡片、详情表格
- 恢复边框间距和响应式布局

## 涉及的文件
- `zhi2-web-admin/src/views/benefit/alert/index.vue`
- `zhi2-web-admin/src/views/maintenance/depositNotice/benefit/index.vue`
- `zhi2-web-admin/src/views/property/complex/index.vue`
- `zhi2-web-admin/src/views/evaluation/creditChangeDeclaration/detail.vue`
- `zhi2-web-admin/src/views/publicQuery/complex/components/committeeTable.vue`
- `zhi2-web-admin/src/views/company/userManagement/operator/index.vue`

## 验证
- 来源: cursor session `73c71c1b-5198-4b26-a346-52710620b322`
- 代码库: none

## 验证与归属
- 所属项目：产品2.0
- 验证证据：extracted source=cursor project=产品2.0
- 来源会话：73c71c1b-5198-4b26-a346-52710620b322

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "alert_fold_cards",
  "source_extraction_id": "dff9b0dfa14544cfa914d2f988a5f039",
  "version": 1,
  "memory_type": "entities"
}
-->