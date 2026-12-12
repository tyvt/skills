# zentao-resolve.mjs
zentao-resolve.mjs 是 DSH zentao-analyzer 技能下生成禅道 Bug 写回命令序列的本地脚本，位于 `D:\repository\skills\zentao-analyzer\zentao-resolve.mjs`。

## 定位与历史
- 已自测通过；把 session open→开事务→UPDATE zt_bug→INSERT zt_action→复核→commit→close 封成固定 JSON mcp_gateway 序列，早期称全套 8 步且每步带 connection_name 与核验点。
- 2026-11-10 降本审计新增此脚本替代文档提醒并强制 connection_name；内部 dbx 指导改称 DBX.md，并写为“首选跑脚本，手工流程仅降级用”。
- audit_status: valid；last_checked: 2026-11-29T07:54:40+08:00；涉及文件存在、路径吻合、附会话ID/基线/验证证据，无矛盾；2026-11-27T06:08:19+08:00 审计确认固定 zt_action+UPDATE zt_bug 序列有效。

## 参数与评论
- 早期只声明 bugId/commentHTML；当前支持 bugId、短评论位置参数、--comment-file、--comment-b64、--attach；设计意图是只暴露 bugId 和 comment，杜绝漏 connection_name、列数不匹配等复发错误。
- 推荐 `node D:\repository\skills\zentao-analyzer\zentao-resolve.mjs <bugId> --comment-file <path>` 或 `node D:\repository\skills\zentao-analyzer\zentao-resolve.mjs <bugId> --comment-b64 <base64>`，优先 UTF-8 文件；实际运行需用 node 执行本地 .mjs。
- b64 用 `[Convert]::ToBase64String([Text.Encoding]::UTF8.GetBytes($html))`；文件/base64 评论去末尾换行，`'` 转义为 `''`，校验 bugId 正整数和 comment 非空。
- 位置参数 `<commentHTML>` 仅适合短文本；comment 含 `'`、换行或 HTML 时禁用（bug6402 触发 PowerShell ParserError），兼容旧用法 `node zentao-resolve.mjs <bugId> <commentHTML>`。
- `--attach <fileID:ext,...>`（如 `23494:png,23178:gif`）格式错会退出；附件追加禅道 `<img src="{id.ext}" ... fileID=id>`，`files` 用逗号分隔 fileID 或 NULL。

## 执行契约
- 脚本只打印可照抄的 mcp_gateway JSON 调用序列和各步核验点，不自行执行，本地插件/离线脚本不能驱动该事务序列。
- 每步必带 `connection_name`，事务内还要带 `session_id`；只写新禅道（`connection_name: "新禅道"`），禁止手工拼 INSERT。
- comment 走 HTML，写根因、修复、验证证据；回写后复核 `resolvedBy`、`resolvedDate`、`resolution` 已落库。
- 生成 bug/resolved 的 `UPDATE zt_bug`，硬编码 `objectType='bug'`；只支持 zt_bug，不能回写 task，story 需独立事务 SQL。
- `zt_action` 严格 14 列，`files` 无附件用 NULL、`read` 反引号；有 `--attach` 时另生成 5b `UPDATE zt_file SET objectType='bug',objectID=<bugId>,addedBy,addedDate` 挂附件。

<!-- MEMORY_FIELDS
{
  "category": "工具",
  "name": "zentao_resolve",
  "source_extraction_id": "429323e431944d1abd5cb3024d4b7341",
  "version": 8,
  "memory_type": "entities"
}
-->