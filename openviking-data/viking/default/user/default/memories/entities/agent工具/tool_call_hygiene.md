# tool-call-hygiene
tool-call-hygiene 是 agent 工具调用自愈规范，SKILL.md 位于 C:\Users\Administrator\.dsh\skills\tool-call-hygiene（由 C:\Users\Administrator\. 与 dsh\skills\tool-call-hygiene 解析），另含 dsh/AGENTS.md。

## 核心原则
- 绝大多数工具错误是模型行为/契约违反而非 harness bug；出错先查表修正，重试一次仍失败就换本质不同方案，绝不原样重复坏调用。
- 空参数连续出现 2 次立即收尾换会话，这是模型退化信号而非形状错误。
- cost-meter：pwsh 的 INVALID_ARGS 连续 3 次后禁止原样再发，须先加载本 skill，换工具/换参数/缩范围后再试。
- session_search 超时则缩小范围（加 session_id/时间范围/更短 query），改走 context-mode MCP。
- 真正执行本地命令/构建/检索必须用 orchestrate op:"full"（generate_command→security_guard→_run_pwsh，回传 exit/stdout/stderr）；op:"tool" 只做文本加工、不执行 pwsh，全局强制；确需直跑窄命令先缩到单文件/单模块。

## 自愈表要点
- agent-guard 已自动兜底工具名、参数形状、PowerShell 与供应商失败；本表只列插件覆盖不到的错误码，修复后仍报错须对照原文 schema 人工核对一次。
- FS_NOT_OBSERVED：改/写已存在文件前先 read，新建文件不需要先读；FS_STALE_VERSION：read 后被改须重读并 rebase。
- FS_EDIT_NOT_FOUND：old_string 未精确匹配，重读用唯一完整片段；FS_AMBIGUOUS_EDIT：用更长带上下文片段或 replace_all。
- INVALID_ARGS（arguments:"{}"）：长上下文退化漏吐必填参数，连续 2 次收尾换会话；TOOL_TIMEOUT：拆小、加 timeoutMs 或转后台 job_output。
- search/web 失败换关键词或 URL，grep 过滤字段是 include 不是 glob；达梦查表/列先查 ALL_TABLES/ALL_TAB_COLUMNS；worktree 路径须用 worktree 内路径。

## 归属与来源
- 来源：2026-11-09 agent 运维报告；随提交 c7f682f5 合入 main。
- 审计 valid，last_checked 2026-11-28T00:21:06+08:00：SKILL.md 存在，dsh/AGENTS.md 命中 tool-call-hygiene/空参数/context-mode/session_search。
- skill 正文受 token-guard 截断，仅保留前 2500 字，不要为补全文整篇重读。

<!-- MEMORY_FIELDS
{
  "category": "agent工具",
  "name": "tool_call_hygiene",
  "source_extraction_id": "8b911b114a27456888fbaa1b2ed1c30a",
  "version": 2,
  "memory_type": "entities"
}
-->