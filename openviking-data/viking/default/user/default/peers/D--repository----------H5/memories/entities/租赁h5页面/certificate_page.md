# 租赁备案证明页 certificate.vue
记录 `src/pages/leaseContract/certificate.vue` 的证明信息展示、下载与路由辅助实现。

## 证明信息展示
- `info` ref 初始含示例值：`applyNo='BA202611160042'`、`address='姑苏区干将东路128号3幢502室'`、`lessor='张*明'`、`lessee='李晓雨'`、`date='2026-11-16'`。
- 模板含“电子备案证明原图展示卡片”注释（第35行）；根容器为 `min-h-[884px] max-w-[390px] mx-auto flex flex-col bg-light-surface`。

## 下载逻辑
- 从 `'../../api/leaseContract'` 导入 `certificate as getCertificate`。
- `download()` 调 `getCertificate({})`；返回 `data.url` 时 `uni.downloadFile` 下载并在 success 中 `uni.openDocument({ filePath: r.tempFilePath })`，否则 toast “证明生成中，请稍后”，异常静默 catch。

## 路由与辅助函数
- `showSave` 与 `showRole` 通过 `__ref`（`ref as __ref`）创建，初始 `false`。
- `__routes` 把多个原型 HTML 路径映射到 H5 路由，含 `certificate-preview/CertificatePreview.html` → `/pages/leaseContract/certificate`、`ROLE_TENANT`/`ROLE_LANDLORD` → propertyVerify，`TAB:` 前缀表示 switchTab。
- `go(key)`：`BACK` 时 `uni.navigateBack()`；`TAB:` 前缀用 `uni.switchTab`；否则 `uni.navigateTo`；无映射直接返回；`selectRole = go`。
- `removeCoOwner(e)` 移除最近的 `.co-owner-item`；`removeFile(e)` 移除最近的 `[class*=file]`、`[class*=file-item]` 或 `li` 节点。


<!-- MEMORY_FIELDS
{
  "peer_id": "D--repository----------H5",
  "category": "租赁H5页面",
  "name": "certificate_page",
  "source_extraction_id": "82a91029e7af46838d2ae0b1d553622d",
  "version": 1,
  "memory_type": "entities"
}
-->