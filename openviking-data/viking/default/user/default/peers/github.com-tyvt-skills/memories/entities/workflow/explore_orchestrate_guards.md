# 探索与命令编排门禁
github.com-tyvt-skills 会话中探索文件与执行本地命令有多条门禁：首次探索先派只读子代理、禁止重复整读、grep 与命令须走 orchestrate op:full。

## 探索门禁
- explore-outsource（P0-2）：本会话首次探索前须先派 dsh-explore 只读子代理；未知根/跨模块/批量≥3 一律先派，主控只收 ≤30 行结论并带 offset/limit 局部读；确需主控直探的精确 read/pwsh 可豁免；已派子代理则忽略。
- agent-guard：文件已被整读过则不要重复整读，改用 grep 定位关键行。
- 违反时以 Error 消息反馈并给出推荐做法。

## 命令编排门禁
- orchestrator-gate：grep 等检索/命令操作必须走 orchestrate 编排器，禁止宿主直跑，否则报 ORCHESTRATION_REQUIRED。
- 本地真正执行命令/构建/检索须用 orchestrate {op:"full", request:...}（真实跑 pwsh Select-String/rg 并回传 exit/stdout/stderr）；op:"tool" 只做纯文本加工、不执行 pwsh。
- 多仓库记忆提取链中 orchestrate op:full 若报「编排失败」则改 pwsh 直读（Get-Content -LiteralPath -Encoding UTF8）且不重复尝试。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "workflow",
  "name": "explore_orchestrate_guards",
  "source_extraction_id": "f81c7e61fa854fce8cb34c83b6113479",
  "version": 1,
  "memory_type": "entities"
}
-->