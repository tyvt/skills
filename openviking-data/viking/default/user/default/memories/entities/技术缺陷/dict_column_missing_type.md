# 字典列缺少 type: 'dict' 导致显示码值
列配置仅有 `dictUrl` 而缺少 `type: 'dict'` 时，字典列不生效，单元格仍走 `getCell` 原样显示码值；需补充 `type: 'dict'` 修复。

## 问题根因
- 列配置仅有 `dictUrl`、缺少 `type: 'dict'`，导致字典列未生效，列表仍显示码值
- 仅有 `dictUrl` 时单元格仍走 `getCell` 原样显示码值

## 解决方案
- 为列配置补充 `type: 'dict'`，与 `buildingTable.vue` 的写法保持一致

## 验证与归属
- 来源：gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited 会话（2026-12-02）


<!-- MEMORY_FIELDS
{
  "category": "技术缺陷",
  "name": "dict_column_missing_type",
  "source_extraction_id": "c3f1a9ea82ff47e189933ffcaf823e07",
  "version": 1,
  "memory_type": "entities"
}
-->