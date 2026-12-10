# zentao-resolve.mjs（实体记录）
zentao-resolve.mjs 是推荐用于生成 Zentao bug 写回命令的本地脚本。

## 用法
- 脚本位于 `D:\repository\skills\zentao-analyzer\zentao-resolve.mjs`。
- 优先使用 `node <script> <bugId> --comment-file <path>` 或 `node <script> <bugId> --comment-b64 <base64>`。
- 位置参数 `<commentHTML>` 形式仅适用于不含引号、换行或 HTML 的短评论。
- 脚本会将单引号转换为双写单引号，并移除文件或 base64 评论末尾的换行。
- `--attach "23494:png,23178:gif"` 追加内嵌图片、填充 `files` 列，并将上传文件附加到该 bug。

## 行为
- 脚本只打印 `mcp_gateway` 序列，不自行执行该序列。
- 生成的步骤包括 session open、begin transaction、UPDATE、INSERT、verification、commit 和 close。
- 每个生成步骤必须包含 `connection_name`，并在适用时包含 `session_id`。
- 生成的事务序列不能由本地插件或离线脚本直接驱动。
- 脚本仅通过 `zt_bug` 和 `objectType='bug'` 处理 bug；不能写回任务工单。

<!-- MEMORY_FIELDS
{
  "category": "script",
  "name": "zentao_resolve_script",
  "source_extraction_id": "4a4a1bb3532e4fef98132e327109731a",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "category": "script",
  "name": "zentao_resolve_script",
  "source_extraction_id": "4a4a1bb3532e4fef98132e327109731a",
  "version": 1,
  "memory_type": "entities"
}
-->