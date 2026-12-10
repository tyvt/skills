---
audit_status: valid
last_checked: 2026-11-28T19:47:47+08:00
verdict_note: 苏州市房地产监测V3 companyRecord.js-38 存在 LEASE_CHANGE_FLOW_BUS_CODE 导出，与缺失导出致构建失败并修复一致
---
# zhi2-web-admin 缺失导出导致构建中断
`companyRecord.js` 中缺少 `LEASE_CHANGE_FLOW_BUS_CODE` 导出导致 zhi2-web-admin 门户构建失败，直到 2026-11-11 才修复。

## 根因
- `AgencyBasicInfoDetail.vue`（在 bug 6365 中为租赁组织变更 `isLeaseOrgan` 分支添加）从 `companyRecord.js` 导入 `LEASE_CHANGE_FLOW_BUS_CODE`。
- 该导出从未加入 `companyRecord.js`，造成 rolldown `MISSING_EXPORT` 错误，使整个门户构建失败。

## 修复
- 在 `src/api/company/companyRecord.js` 中、紧邻 `LEASE_CHANGE_APPENDIX_BUS_CODE` 添加 `export const LEASE_CHANGE_FLOW_BUS_CODE = 'zljgbgxq'`（1 个文件，+2）。
- 子模块 `zhi2-web-admin` @ `develop/v3.0.0` 以 `617fa843b` 提交并推送；父仓库 `zhi3-web-admin-h5-g-unlimited` 的 gitlink 更新为 `7173c36` 并推送。
- `npm run build` 退出码 0，eslint 无问题；仅剩既有 Sass `@import` 弃用警告。

## 意义
- 该修复解除了此前因这个无关缺失导出而被阻断的 bug 6464 构建/部署验证。
- `zljgbgxq` 经四个独立来源确认为租赁组织变更 busCode（companyRecordFlowTarget.js:13、companyRecord.js:36、todoRouteRegistry.js、e2e spec）。

<!-- MEMORY_FIELDS
{
  "category": "project",
  "name": "zhi2_build_break",
  "source_extraction_id": "12a4bc7ea2fa4bd3be363b4606f83214",
  "version": 2,
  "memory_type": "entities"
}
-->