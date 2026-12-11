# 承租方步骤页面
`D:\repository\苏州市区租赁一件事H5\src\pages\leaseContract\stepTenantry.vue` 是 Story1546 租赁 H5 的承租方/出租方信息步骤页，使用草稿仓库展示双方信息并进入附件步骤。

## 初始状态
- `tab` 初始为 `承租方`，`lessor` 初始为 `{ name: '张*明', idNo: '6527***********0416', phone: '138****5678', type: '居民身份证' }`。
- `lessee` 初始为 `{ name: '李晓雨', idNo: '320***********5678', phone: '139****2233', type: '居民身份证' }`。
- `showSave` 与 `showRole` 均为 `__ref(false)`，`draft` 来自 `useDraftStore()`。

## 导航与交互
- `next()` 跳转到 `/pages/leaseContract/stepAnnex`。
- `addParty(kind)` 调用 `uni.navigateTo({ url: '/pages/leaseContract/addPersonInfo?kind=' + kind })`。
- `go(key)` 处理 `BACK`、`TAB:` 前缀和其他路由；`selectRole = go`。
- `removeCoOwner(e)` 删除最近的 `.co-owner-item`，`removeFile(e)` 删除最近的 `[class*=file]`、`[class*=file-item]` 或 `li`。


<!-- MEMORY_FIELDS
{
  "peer_id": "D--repository----------H5",
  "category": "租赁H5页面",
  "name": "tenantry_step_page",
  "source_extraction_id": "2c5be9a9ede2402d9325c57d43f2fa3a",
  "version": 1,
  "memory_type": "entities"
}
-->