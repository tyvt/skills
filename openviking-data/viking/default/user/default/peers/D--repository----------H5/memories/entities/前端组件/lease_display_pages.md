# 租赁合同详情与凭证页
记录 2026-12-11 搜索结果中租赁合同详情页、凭证页和记录编号页面的示例字段与状态。

## 详情状态
- detailTenantry.vue 的 `state` 为“已备案”；申请时间行显示“2026-11-12 10:05 · 工业园区住建”。
- detailTenantry.vue 显示地址“工业园区星湖街218号12幢901”，区域为“工业园区”。
- detailLeaser.vue 的 `state` 为“审核中”；出租方显示“张*明”，承租方显示“李晓雨”。

## 凭证与记录
- certificate.vue 的 `info` 为 `applyNo:'BA202611160042'`、地址“姑苏区干将东路128号3幢502室”、出租方“张*明”、承租方“李晓雨”、日期“2026-11-16”。
- repeatRecord.vue 显示备案记录编号 `BA202611120018`。

<!-- MEMORY_FIELDS
{
  "peer_id": "D--repository----------H5",
  "category": "前端组件",
  "name": "lease_display_pages",
  "source_extraction_id": "a78da96f16394614ac947aea1eee40fe",
  "version": 1,
  "memory_type": "entities"
}
-->