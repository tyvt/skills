# DSH 原始会话日志
`~/.dsh/sessions/<enc-cwd>/session-<id>/session.v4.jsonl.zstd` 保存 DSH 原始交互事件，用于精确统计 skill 等工具调用。

## 位置与格式
- Windows 下实际路径示例：`C:/Users/Administrator/.dsh/sessions/--C-Users-Administrator-Documents-deepseek-harness-default-workspace--/<session-id>/session.v4.jsonl.zstd`。
- `.jsonl.zstd` 是「多帧追加」格式：一次交互追加一帧，全文件含上千个 zstd 帧。
- 整文件用 `zlib.zstdDecompressSync` 只能解压第一帧（仅拿到 session 头一行）；必须按 magic `28 B5 2F FD` 切帧后逐帧解压再拼接。
- 解压结果按行 `JSON.parse`，得到 `tool/call`、`tool/result` 等事件。

## 事件结构与统计口径
- `tool/call` 事件的 `data.name` 是工具名、`data.callId` 是调用 id；用 `nameByCall[callId] = name` 建映射。
- `tool/result` 事件用 `data.toolCallId` 关联调用；工具错误看 `data.error`。
- skill 调用的 `arguments` 是 JSON 字符串，形如 `{"name":"long-term-memory"}`。
- 统计 skill 用量按 `data.name === 'skill'` 的 `tool/call` 计数，再按 `arguments` 中的 name 分组。

## 相关文件
- `D:/repository/skills/token-frugal/templates/workflow-audit.mjs` 含经过验证的多帧 zstd 解压与事件解析代码（`zstdDecompressAll`、`load`），可复用。

<!-- MEMORY_FIELDS
{
  "category": "会话日志",
  "name": "DSH 原始会话日志",
  "source_extraction_id": "4e9de2d073454edc9312d480d68d70e3",
  "version": 1,
  "memory_type": "entities"
}
-->