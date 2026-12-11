# session handoff（技能）
DSH 的 session-handoff 技能把未完成状态落成本地九节交接文档，在成本将耗尽或用户要求交接时排定新会话接续；只传状态，不替新会话干活。触发、载荷与排程细则见同身份偏好记忆「交接触发与禁止状态」「交接载荷与排程」。

## 资源与产物
- 资源根目录 `C:/Users/Administrator/.dsh/skills/session-handoff`，相对路径按此解析并按需加载；token-guard 只保留前 2500 字时按给定步骤执行，不整篇重读。
- `.md` 用文本读取，`read_image` 仅支持 PNG/JPEG/WebP/GIF。
- 下一跳计划门之前设置 frontmatter `approved_sha256`、`status:approved`、`human_confirmed:true`；交接文档写入 `D:/plan/<workspace>/HANDOFF-CHAIN-<chain_id>-hop<N>-<yyyyMMdd-HHmm>.md`，不覆盖同名文件、目录不存在先建。

## 续接判定
- 2026-12-11 确认：第 9 节「新会话第一步」只是下一跳起始建议；若这些项刚完成、成本约 200k 远低于 1.00M 且用户明确「确认接续」，不应提前交接，应继续当前会话剩余 P0 项。
- 每次会话只交接一次，不重复排程；第 4 节为空或 hop≥maxHops 时终止不排程（2026-12-11 交接文档按此执行）。
- 另有记录称 P0/AGENTS.md 规定无 maxHops、禁止末跳标记，终止仅取决于第 4 节为空或第 9 节达成。

## 已知坑
- `git-ab.mjs --fetch` 无网络会失败，本地 ahead/behind 检查省略 `--fetch`。
- 绝不用 `git add -A`。
- `ALL_DATA` 不是 window 全局。
- `agent-browser select @e3` 对 930955 无效，使用完整标签。
- `schedule_create` 拒绝非严格未来的 `DTSTART`（not_future）；调用前用 `Get-Date` 现算并留足缓冲（2026-12-10 观察到 174428 失败、174527 成功）。

<!-- MEMORY_FIELDS
{
  "category": "skill",
  "name": "session_handoff",
  "source_extraction_id": "5046360d0bf74e72945f71014d66b08b",
  "version": 29,
  "memory_type": "entities"
}
-->