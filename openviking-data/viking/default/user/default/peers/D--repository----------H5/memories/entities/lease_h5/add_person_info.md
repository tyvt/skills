# 添加人员信息页面
`src/pages/leaseContract/addPersonInfo.vue` 用于在 Story1546 租赁 H5 中录入承租方或出租方个人信息。

## 表单
- `src/pages/leaseContract/addPersonInfo.vue` 要求用户填写与证件一致的姓名和有效联系方式。
- 输入项包括 `form.name`（占位符 `请输入承租方姓名`）、证件信息下拉项、`form.idNo`（占位符 `请输入证件号码`）和 `form.phone`（占位符 `请输入联系电话`）。
- 页面有 tab 按钮调用 `go('../tenant-add-company/TenantAddCompany.html')`。
- 根视图使用 `bg-light-surface text-light-on-surface font-body antialiased`，字段标签使用 font-body 文本和 light outline 辅助文本样式。

## 上传
- 上传提示要求 png、jpg 或 jpeg 图片且不超过 3MB；可见示例为 `身份证正面.jpg` 和 `身份证反面.jpg`，均显示为已上传并带检查图标和删除图标。


<!-- MEMORY_FIELDS
{
  "category": "lease_h5",
  "name": "add_person_info",
  "source_extraction_id": "2c5be9a9ede2402d9325c57d43f2fa3a",
  "peer_id": "D--repository----------H5",
  "version": 2,
  "memory_type": "entities"
}
-->