# attachment Store
`attachment` Pinia store 管理 Story1546 租赁 H5 的附件列表。

## 定义
- 文件位于 `src/stores/attachment.js`，由 `defineStore('attachment', {...})` 创建。
- `state` 只有 `files: []`。
- 文件注释标注“附件列表(Story1546)”。

## 操作
- `setFiles(files)` 将 `files || []` 赋值到 `this.files`。
- `addFiles(files)` 将 `files || []` 追加到 `this.files`。
- `removeAt(index)` 用 `splice(index, 1)` 删除指定下标附件。
- `toIds()` 返回 `files.map((f) => f.id || f.uuid).filter(Boolean)`。


<!-- MEMORY_FIELDS
{
  "peer_id": "D--repository----------H5",
  "category": "前端状态库",
  "name": "attachment_store",
  "source_extraction_id": "ea52cbe9592749cb95a9c506d17e9373",
  "version": 1,
  "memory_type": "entities"
}
-->