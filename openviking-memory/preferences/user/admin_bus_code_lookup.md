---
audit_status: valid
last_checked: 2026-11-29T04:18:14+08:00
verdict_note: 苏州V3 companyOrgan.js 命中 COMPANY_ADMIN_BUS_CODE_BY_ORGAN_TYPE/resolveCompanyAdminBusCode/resolveCompanyAdminContextBusCode。
---

- 在 `src/constants/companyOrgan.js` 中定义 `COMPANY_ADMIN_BUS_CODE_BY_ORGAN_TYPE` 与 `COMPANY_ADMIN_CHANGE_BUS_CODE_BY_ORGAN_TYPE` 查表，并按组织类型用表查询实现 `resolveCompanyAdminBusCode`/`resolveCompanyAdminChangeBusCode`。
- 新增 `resolveCompanyAdminContextBusCode(route, organType, isChange)`，按菜单 `meta.busCode` 与上下文匹配，失败则回退到组织类型查表；补全租赁 `filePath` 与路由路径推断。


<!-- MEMORY_FIELDS
{
  "user": "user",
  "topic": "admin_bus_code_lookup",
  "source_extraction_id": "e200e187630443f8843d3946fdef9396",
  "version": 1,
  "memory_type": "preferences"
}
-->