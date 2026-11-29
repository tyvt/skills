---
audit_status: valid
last_checked: 2026-11-29T15:18:26+08:00
verdict_note: 园区物管命中 HouseAssetDialog.vue 与 displayValueWithUnit，单位拼接于值后属实。
---
# HouseAssetDialog单位拼接于值后
园区物管 HouseAssetDialog.vue 中单位需拼接于值后而非 label 后。

## 问题描述
- `houseArea` 增 `unit:'㎡'`、`amount` 增 `unit:'元'`，模板需将单位拼接于值后而非 label 后。

## 解决方案
- 模板调用 `displayValueWithUnit(form[prop], f.unit)` 将单位拼接于值后，label 保持为面积/金额。

## 验证与归属
- 所属项目：repository
- 验证证据：extracted source=cursor project=repository
- 涉及文件：HouseAssetDialog.vue
- 来源会话：c966644d-67ff-4f63-b8b6-57e06e8c7220；代码基线：none

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "house_unit_display",
  "source_extraction_id": "521472eab75e4ad389f3eebfdb229651",
  "version": 1,
  "memory_type": "entities"
}
-->