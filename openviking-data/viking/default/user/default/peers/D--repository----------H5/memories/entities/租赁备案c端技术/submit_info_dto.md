# SubmitInfoDto
`SubmitInfoDto` 是租赁合同备案 C 端提交接口使用的流程提交 DTO。

## 位置
- 路径 `common-api/src/main/java/com/zhishu/commonApi/flowable/api/domain/dto/SubmitInfoDto.java`。

## 字段
- 字段：`id`、`busCode`、`path`、`deptId`、`submitTittle`、`procDefId`、`variables`、`startUserId`、`startUserName`、`oldTaskId`。
- `id` 标注 `@NotNull(message = "数据主键不能为空")`，说明为“业务数据ID”。


<!-- MEMORY_FIELDS
{
  "peer_id": "D--repository----------H5",
  "category": "租赁备案C端技术",
  "name": "submit_info_dto",
  "source_extraction_id": "61a00aaf1df14483a17572bf30fe6f8e",
  "version": 1,
  "memory_type": "entities"
}
-->