# 信息报送备案资金单位修复
苏州市房地产监测V3 修复禅道 7147：详情页「完成交付所需后续资金」单位显示为元，与编辑页万元不一致。

## 问题根因
- 只读详情模板 `detail.vue:300` 与 `changeDetail.vue:351` 将 `unit` 写成 `元`
- 编辑页输入控件使用 `unit="万元"`，两处单位不一致
- 截图中「累计已售且交付住宅面积」显示单位元（应为㎡），属另一缺陷，不在本单范围

## 修复方案
- 将 `detail.vue`、`changeDetail.vue` 中该字段 `unit` 从 `元` 改为 `万元`
- 剔除误入提交的无关 `options` 行，提交保持仅两处改动（+2/-2）
- 子模块提交 `dc127ac0c`；eslint 0 errors；build exit 0

## 验证与归属
- agent-browser 实机验证：详情页显示「完成交付所需后续资金 50.00万元」（修复前 50.00元）
- 验证截图已入会话并展示，用户确认通过
- 所属项目：苏州市房地产监测V3；禅道缺陷：7147；会话日期：2026-12-01
- 待续（hop2 接续）：推送子模块、恢复 hooksPath、父仓 gitlink 提交推送、禅道回写、清理

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "funding_unit_fix",
  "source_extraction_id": "da63696ae60f43238cce695afc0e56cd",
  "version": 1,
  "memory_type": "entities"
}
-->