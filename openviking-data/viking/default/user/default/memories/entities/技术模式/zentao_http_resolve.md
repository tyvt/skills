# 禅道 HTTP 解决回写
禅道 bug 从 active 到 resolved 并填写解决方案需要 HTTP 表单提交；DBX 绕过时必须在同一事务写入 `zt_action`。

## 审计信息
- 审计状态为 valid；最后核对时间 2026-12-10T15:12:52+08:00；结论为抽检 file-line 证据一致（如 SysMsgVo 无 `readFlag`、`flood-token-v1@request.ts-208`），未见隐私泄露、测试垃圾或幻觉。
- 2026-11-29T03:27:35+08:00 的审计确认技能目录含 HTTP 回写字段 `resolvedBuild` 和 `resolution`。
- 会话 `10c9e5a2-a290-4d2f-903a-f6b3dabeb01a` 的请求三已验证，解决方案 comment 写入 `zt_action` id=81682；基线为 `8cd518d`。
- 相关技能路径为 `C:\Users\Administrator\.\dsh\skills\zentao-analyzer`，主 SKILL.md 正文只读、细节按子场景读取；主文“六、回写禅道”章节涵盖 HTTP 回写字段。

## 表单规则
- 表单 `<form id="zin_bug_resolve_{id}_form">` 中的 `<input name="uid">` 必须原样返回；缺少 uid 时提交只会重新渲染页面。
- `resolvedBuild` 即使没有红星也必填，传 `trunk`；否则返回 `{"result":"fail","message":{"resolvedBuild":["『解决版本』不能为空。"]}}`。
- `resolution` 只接受 `fixed`、`bydesign`、`duplicate`、`external`、`notrepro`、`postponed`、`willnotfix`、`productized`，中文“已解决”会失败。
- 提交前收集 uid、`resolvedBuild` 和 `resolution`，`resolution` 使用枚举值；提交后同时核对 `zt_bug` 状态与 `zt_action` 历史，关闭是单独步骤。

## 回写实践
- DBX 绕过必须 INSERT `zt_action` 并在同一事务写 comment/files，不能只 UPDATE `zt_bug`。
- 状态边界为 active → resolved → closed。
- 解决方案 comment 用三段：根因机制、修复点（文件/接口/字段）、提交 ID。
- `assignedTo` 按“谁报告谁验证”返回报告人，并在报告中说明该选择。
- zui-create 组件 JSON 用正则提取 → `html.unescape` → `json.loads` → 按 `name` 选择 `items`。

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "zentao_http_resolve",
  "source_extraction_id": "429323e431944d1abd5cb3024d4b7341",
  "version": 6,
  "memory_type": "entities"
}
-->