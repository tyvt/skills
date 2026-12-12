# AppendixUploadParam 附件上传参数
`AppendixUploadParam` 是附件上传接口的请求参数对象，用于通用上传和匿名上传。

## 必填字段
- `busId`（业务单据id）带 `@NotBlank`
- `appendixConfigId`（附件配置id）带 `@NotBlank`
- `busCode`（业务编码）带 `@NotBlank`

## 可选字段
- 可选字段：`version`、`dirVersionId`、`companyId`、`projectId`、`buildingId`、`unitId`、`roomId`、`remark`


<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "appendix_upload_param",
  "source_extraction_id": "e5951c3d608f47b882aad31450c0dca3",
  "version": 1,
  "memory_type": "entities"
}
-->