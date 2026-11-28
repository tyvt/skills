---
audit_status: valid
last_checked: 2026-11-29T02:42:39+08:00
verdict_note: 宜兴公共收益building/project/detail.vue仅含landPlotName，土地使用权人/land_use等10项宗地字段已删除，地块名称改非必填，符合记忆。
---
# 详情页删除宗地字段保留form兼容后端
两个详情页同步删除土地使用权人等10项宗地字段时，地块名称改非必填并移除校验及`land_use`等字典加载；编辑表单模板、`contentInfo`展示及校验规则更新，`form`对象保留被删属性兼容后端接口。

## 问题背景
- 两个详情页（building/project/detail.vue、building/projectChange/detail.vue）同步删除以下10项宗地字段：土地使用权人、地类（用途）、独用面积（㎡）、分摊面积（㎡）、使用权面积（㎡）、使用权获取方式、土地批准文件类型、土地批准文件号、土地使用年限、不动产权证号
- 地块名称改为非必填，移除校验及`land_use`等字典加载

## 修复方案
- 更新编辑表单模板、`contentInfo`展示及校验规则
- `form`对象保留被删属性以兼容后端接口，避免接口报错

## 验证与归属
- 验证证据：extracted source=cursor
- 涉及文件：zhi2-web-admin/src/views/building/project/detail.vue、zhi2-web-admin/src/views/building/projectChange/detail.vue
- 所属项目：宜兴公共收益；代码基线：none；来源会话：18455adf-34c9-4286-9e7f-a9345489d87e

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "detail_land_fields",
  "source_extraction_id": "bc27f70ff67b4a3a93432ce7305a6b9a",
  "version": 2,
  "memory_type": "entities"
}
-->