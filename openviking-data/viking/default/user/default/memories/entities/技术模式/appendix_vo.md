# AppendixVo 附件上传结果
`AppendixVo` 是附件上传接口返回的附件视图对象，前端取上传结果主键时应使用 `appendixId`。

## 字段
- 字段：`appendixConfigId`、`appendixConfigName`、`appendixId`、`busId`、`busCode`、`fileName`、`fileType`、`fileSize`、`fileSite`、`fileThumbnailSite`
- 字段：`createUser`、`createTime`、`updateUser`、`updateTime`、`remark`、`previewTicket`

## 主键约定
- 上传接口返回的附件主键字段名是 `appendixId`，不是 `id`（前端取上传结果须用 appendixId）


<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "appendix_vo",
  "source_extraction_id": "e5951c3d608f47b882aad31450c0dca3",
  "version": 1,
  "memory_type": "entities"
}
-->