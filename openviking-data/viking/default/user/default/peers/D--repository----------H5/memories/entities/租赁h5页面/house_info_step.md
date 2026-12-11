# 房屋信息步骤页面
`D:\repository\苏州市区租赁一件事H5\src\pages\leaseContract\stepHouseInfo.vue` 是 Story1546 租赁 H5 的房屋信息步骤页，维护房屋用途与共有人并推进到租赁信息步骤。

## 表单状态
- `draft` 来自 `useDraftStore()`；`form` 初始化为 `{ useType: '住宅', hasCoOwner: '否', coOwners: [{ name: '', idNo: '' }] }`。
- `useTypes` 为 `['住宅','公寓']`，`coOwnerOptions` 为 `['是','否']`，`expand` 为 `ref(false)`。
- `verify` 由 `computed(() => draft.houseInfo || {})` 得出，`addCoOwner()` 向 `form.coOwners` 追加 `{ name: '', idNo: '' }`。

## 流转与工具
- `next()` 用 `draft.patch({ houseInfo: { ...verify.value, ...form } })` 合并草稿后跳转到 `/pages/leaseContract/stepLeaser`。
- 文件导入 `coOwner` 接口，并包含 `showSave`、`showRole`、`__routes` 与 `selectRole = go`。
- `go(key)` 处理 `BACK` 返回、`TAB:` 前缀 `switchTab`，否则 `navigateTo`；`removeCoOwner(e)` 删除最近的 `.co-owner-item`，`removeFile(e)` 删除最近的 `[class*=file]`、`[class*=file-item]` 或 `li`。


<!-- MEMORY_FIELDS
{
  "peer_id": "D--repository----------H5",
  "category": "租赁H5页面",
  "name": "house_info_step",
  "source_extraction_id": "2c5be9a9ede2402d9325c57d43f2fa3a",
  "version": 1,
  "memory_type": "entities"
}
-->