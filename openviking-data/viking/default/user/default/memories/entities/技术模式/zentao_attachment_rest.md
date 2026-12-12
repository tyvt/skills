# 禅道附件DBX与REST
禅道附件 DBX 与 REST 用于定位 `zt_file` 附件、下载文件，并上传任务验证截图或 GIF。

## 表定位
- 禅道附件表列为 `id`（主键）、`pathname`、`title`、`extension`、`size`、`objectType`、`objectID`、`gid`、`addedBy`、`addedDate`、`downloads`、`extra`、`deleted`；没有 `fileID` 列，SELECT `fileID` 会 ERROR 1054（42S22），附件要按 `id` 加 `objectType/objectID` 定位。

## 下载
- Web 登录会跳改密页；二进制下载用禅道 REST v1 Token：POST `/api.php/v1/tokens` 带 `{account,password}` 得 201 token，再 GET `/api.php/v1/files/<fileID>` 带 `Token` 头，不走 `/download`；`zt_user.password` 存明文 md5。

## 上传
- 前端任务上传走 `POST /api.php/v1/files` 的 multipart 字段 `imgFile`（不是 `file`）+ `uid`、Token 头，返回 `{id,url}`。


<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "zentao_attachment_rest",
  "source_extraction_id": "768c9c4f884a4f19af50142263631755",
  "version": 1,
  "memory_type": "entities"
}
-->