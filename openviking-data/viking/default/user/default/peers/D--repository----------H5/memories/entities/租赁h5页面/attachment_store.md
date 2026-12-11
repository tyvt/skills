# 附件状态仓库
`D:\repository\苏州市区租赁一件事H5\src\stores\attachment.js` 是 Story1546 租赁 H5 的 Pinia 附件列表仓库，供页面保存和提取附件标识。

## 定义
- `useAttachmentStore = defineStore('attachment', ...)`，状态为 `files: []`。

## 方法
- `setFiles(files)` 将 `this.files` 设为 `files || []`。
- `addFiles(files)` 将 `files || []` 展开追加到 `this.files`。
- `removeAt(index)` 用 `splice(index, 1)` 删除指定位置附件。
- `toIds()` 返回 `this.files.map((f) => f.id || f.uuid).filter(Boolean)`。


<!-- MEMORY_FIELDS
{
  "peer_id": "D--repository----------H5",
  "category": "租赁H5页面",
  "name": "attachment_store",
  "source_extraction_id": "2c5be9a9ede2402d9325c57d43f2fa3a",
  "version": 1,
  "memory_type": "entities"
}
-->