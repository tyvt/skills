---
decision_id: -G/zhi2-web-admin-ccac0afd-config
source_repo: 苏住房G/zhi2-web-admin
commit_sha: ccac0afd4dcf1626031f6ec77e2a9398d095c636
created: 2026-08-12
dedup_key: config:474a63e231021a70
memory_type: config
---

# style: 移除表格列多余的align:left配置，统一对齐逻辑



重构了zs-table-column组件的对齐逻辑：当用户未显式设置align和headerAlign时，默认使用left对齐；同时支持单独配置headerAlign或align，自动同步另一侧对齐方式。批量移除了所有业务页面中冗余的align:left配置，减少重复代码，统一表格对齐样式。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->