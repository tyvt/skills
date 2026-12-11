# OpenViking（实体记录）
OpenViking 是该 peer 使用的记忆系统，包含 plugin 和 scheduled audit task。

## 插件与启动
- dsh-memory-plugin 提供 profile-inject injection 和 proactive retrieval。
- Startup script 和 watchdog 位于 C:\Users\Administrator\.openviking\（git repo 位于 master，未配置 remote，因此无法 push；修改前先备份到 .bak）。
- 从 2026-11-25 起，两个 LLM entries 切换为 hy4flash-free primary，并使用 hy4flash points fallback。

## 记忆存储
- 记忆库约有 6585 条 entries，纯 Markdown，没有 frontmatter。
- URI 遵循 viking://user/default/memories/{entities,preferences,_archive}/...
- ov CLI v0.5.5 支持 ls -r、read、write、set-tags、glob 和 --output json。
- Python SDK 没有 top-level exports，因此 scripts 只能使用 CLI。

## 运行时与召回配置（cordis.patch.yml）
- `openviking-memory-runtime`（`@openviking/dsh-memory-plugin`）：endpoint `http://127.0.0.1:1933`，commitTokenThreshold 8000，captureToolResults true，skipSubagentSessions true，mcpToolCallTimeoutMs 90000。
- 召回参数：recallLimit 3，recallMaxTokens 700（recallLimit<6 时插件仍按类别各保 1 条，真正截断靠 recallMaxTokens），scoreThreshold 0.40，recallDedupTurns 8，recallPeerScope actor，profileTokenBudget 800；配置注释日期 2026-11-05。
- `toolSurface: "off"`：关闭常驻 MCP 工具面（原 mcp-dbx 25 工具、mcp-context-mode 11 工具），改由本机 `dsh-mcp-gateway` 提供单一入口 `mcp_gateway` 按需拉起子进程；capture/recall/commit/skills 不受影响。

## 定时审计
- 每日 08:30 的 memory audit task schedule-e31f1263-6af2-4270-9031-b04f4a795ce9 处于 active 状态，target=new；下次运行时间是 2026-11-26 08:30。

<!-- MEMORY_FIELDS
{
  "category": "software_system",
  "name": "openviking",
  "source_extraction_id": "03e45f1b8a5b4f63b71f033be8904070",
  "peer_id": "github.com-tyvt-skills",
  "version": 2,
  "memory_type": "entities"
}
-->