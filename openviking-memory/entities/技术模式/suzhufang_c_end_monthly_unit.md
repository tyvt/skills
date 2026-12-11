# 苏住房防汛C端月报标题单位拼接
苏住房防汛C端在 `src/utils/monthlyReport.ts` 提供 `formatItemNameWithUnit`，用于物业管理信息月报检查项标题拼接单位。

## 实现约定
- 文件路径 `D:\repository\苏住房防汛C端\src\utils\monthlyReport.ts`，函数签名 `formatItemNameWithUnit(itemName: any, unitName: any): string`。
- 后端 detail 接口把名称与单位拆成 `itemName` / `unitName` 两个字段。
- 单位非空时返回 `${name}(${unit})`，否则只返回名称；入参为 null 时按空字符串处理，`unitName` 会 trim。

## 展示口径与来源
- G 端按 `${name}(${unit})` 展示，移动端（防汛C端）沿用同一口径。
- 关联禅道 7435。

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "suzhufang_c_end_monthly_unit",
  "source_extraction_id": "2b06c44ec9ba40b689549d6e3c90be41",
  "version": 1,
  "memory_type": "entities"
}
-->