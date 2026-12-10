- 只把 `zentao-resolve.mjs` 的输出作为 bug 回写模板；不要手写 `INSERT` 语句。
- 当评论包含单引号、换行或 HTML 时，使用 `--comment-file` 或 `--comment-b64`；避免用位置参数传评论。
- 只写入 `新禅道`；绝不要写入旧禅道。
- 每个生成的 `mcp_gateway` 步骤都要带上 `connection_name` 和正确的 `session_id` 执行。
- 回写后复查 `resolvedBy`、`resolvedDate` 和 `resolution`。
- 使用包含根因、修复和验证证据（如构建时间、部署站点、提交号）的 HTML bug 评论。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->