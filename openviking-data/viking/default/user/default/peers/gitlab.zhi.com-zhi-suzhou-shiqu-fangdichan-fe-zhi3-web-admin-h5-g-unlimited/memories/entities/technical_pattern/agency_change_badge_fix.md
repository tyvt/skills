
# 中介变更标记误报修复
zhi2-web-admin 中的 bug 6464 因原始 !== 比较，在中介人员变更表单上显示了虚假的"已变更"标记。

## 根因
- `AgencyPersonnelBasicInfoFormFields.vue` 的 `changeBadge(field)` 在当前表单值与快照 `beforeForm` 之间使用原始 `!==` 比较。
- 兄弟页面使用 mixin `changeObjectMixins.changeBadgeValue`，它把日期规范化为 `yyyy-MM-dd`，并通过 `String` 转换数字/字符串。
- 未做编辑就发起变更时出现多个红色标记，原因是格式/类型不匹配（例如带时间的日期、数字与字符串）。

## 修复
- 替换组件的 `changeBadge`，委托给 mixin `changeBadgeValue`，保留原有的 `changeActive` 守卫。
- 只有规范化后确有差异的值才显示变更标记，与 `AgencyBranchDetail`、`toB/personnelRecord`、`LeasePersonnelDetail` 一致。
- 只改了一个文件：`src/views/institution/agencyPersonnel/components/AgencyPersonnelBasicInfoFormFields.vue`。

## 验证
- 对改动文件运行 `npx eslint`：0 错误、0 新增警告（2 条既有 `el-form-item` 警告与此无关）。
- 生产构建被一处既有的无关错误阻断：`companyRecord.js` 中缺少 `LEASE_CHANGE_FLOW_BUS_CODE` 导出，该文件被 `company/companyManagement/components/AgencyBasicInfoDetail.vue` 使用；不在本 bug 范围内。
- 禅道 bug 6464 已回写为 `resolved/fixed`、`resolvedBy=tiany`、`assignedTo=zhunan`，并附根因 HTML 注释。

## 背景
- 项目：zhi2-web-admin（苏州住房门户），分支 `develop/v3.0.0`。
- 按用户 2026-11-11 选择提交并推送，子模块提交待办。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "category": "technical_pattern",
  "name": "agency_change_badge_fix",
  "source_extraction_id": "9e2988b6bbf64d64ab44c4e9b8cd46cc",
  "version": 1,
  "memory_type": "entities"
}
-->