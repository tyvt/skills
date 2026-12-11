# zentao-resolve.mjs
zentao-resolve.mjs 是 DSH zentao-analyzer 技能下推荐用于生成禅道 Bug 写回命令的本地脚本。

## 定位与功能
- 脚本位于 `D:\repository\skills\zentao-analyzer\zentao-resolve.mjs`，已自测通过。
- 把「session open → 开事务 → UPDATE zt_bug → INSERT zt_action → 复核 → commit → close」封成固定 JSON mcp_gateway 调用序列；早期版本称自动生成全套 8 步调用，每步带 connection_name 及核验点。
- 2026-11-10 降本审计新增此脚本以替代文档提醒并强制 connection_name；DBX.md 回写段已改为“首选跑脚本，手工流程仅降级用”。
- audit_status: valid；last_checked: 2026-11-29T07:54:40+08:00；verdict_note: 涉及文件在对应项目仓存在且路径吻合，附会话ID/基线/验证证据，无矛盾证据，按现状一致判有效。

## 参数与评论
- 当前参数支持 bugId、短评论位置参数、`--comment-file`、`--comment-b64` 与 `--attach`；早期版本只声明 bugId 与 commentHTML 两个参数。
- 推荐命令为 `node D:\repository\skills\zentao-analyzer\zentao-resolve.mjs <bugId> --comment-file <path>` 或 `node D:\repository\skills\zentao-analyzer\zentao-resolve.mjs <bugId> --comment-b64 <base64>`；优先使用 UTF-8 文件。
- `--comment-b64` 使用 `[Convert]::ToBase64String([Text.Encoding]::UTF8.GetBytes($html))`；文件/base64 评论末尾换行会自动去除，脚本内部把 `'` 转义为 `''`。
- 位置参数 `<commentHTML>` 仅适合短文本；bug6402 中单引号破坏 PowerShell 单引号字符串并触发 `ParserError`，所以 comment 含 `'`、换行或 HTML 时禁止走位置参数；兼容旧用法 `node zentao-resolve.mjs <bugId> <commentHTML>`。

## 执行契约
- 脚本只打印 mcp_gateway 序列，不自行执行；照抄执行，每步必带 `connection_name`，适用时还要带 `session_id`；生成的事务序列不能由本地插件或离线脚本直接驱动。
- 禁止手工拼 INSERT；只写新禅道（`connection_name: "新禅道"`）；comment 走 HTML，写根因、修复、验证证据；回写后复核 `resolvedBy`、`resolvedDate`、`resolution` 已落库。
- 脚本生成 bug/resolved 的 `UPDATE zt_bug`，硬编码 `objectType='bug'`；只支持 `zt_bug`/`objectType='bug'`，不能回写 task，story 回写需要独立事务 SQL。
- `zt_action` 严格 14 列，`files` 用 NULL 占位，`read` 必须反引号；2026-11-27T06:08:19+08:00 的审计判定固定 `zt_action` 加 `UPDATE zt_bug` 序列有效。
- 参数只暴露 bugId 和 comment，用于杜绝漏 connection_name、列数不匹配等复发错误；输出为可直接照抄执行的 mcp_gateway 调用序列（JSON）以及各步预期核验点。


<!-- MEMORY_FIELDS
{
  "category": "工具",
  "name": "zentao_resolve",
  "source_extraction_id": "4242abeac8d94afaa47ac36212d41f1b",
  "version": 6,
  "memory_type": "entities"
}
-->