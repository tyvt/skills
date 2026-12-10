---
audit_status: valid
last_checked: 2026-11-28T08:58:33+08:00
verdict_note: 命中 ECONOMIC_INSTITUTIONS_REGION 字典、companyApplyAudit、formatRegion，区域统一改造属实。
---

- 在 companyApplyAudit/index.vue 中，将列表查询参数 `approvalRegion` 改为 `administrativeArea`；将 `region-cascader` 筛选器替换为使用字典 `ECONOMIC_INSTITUTIONS_REGION` 的 `select`；`init()` 先加载字典再请求列表。
- 在 companyApply.js 中添加字段注释和新的 `updateCompanyApply` API；保留 `formatRegion` 并对 `approvalRegion` 做回退，以兼容后端过渡。
- 已在各机构台账管理页面应用，统一行政区处理方式。


<!-- MEMORY_FIELDS
{
  "user": "user",
  "topic": "admin_area_unify",
  "source_extraction_id": "6c363dc7a77448a1a17cc850c32df4b1",
  "version": 1,
  "memory_type": "preferences"
}
-->