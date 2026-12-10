- 执行类任务（跑命令/构建/检索/读大文件/改代码）一律使用 orchestrate {op:"full"}，因其真实执行 _run_pwsh
- op:"tool" 仅做纯文本加工，绝不执行命令、构建或读盘
- 选型须主动判断，不能依赖 gate 拒绝提示纠正：主模型若一开始就选 op:"tool" 不会触发 gate，故规则以 AGENTS.md 与规范主动约束
- 计划审核用 orchestrate 的独立 `op:"plan_review"`（op 枚举含 full|tool|list|plan_review），送审用 `plan_path` 指向 D:\plan\<工作区>\<sessionId>.md（AGENTS.md 禁止手打整篇正文）；reviewer 池首选 `cursor/grok-4.7@256k`（2026-11-26 op:list 实机复核仍在位，旧记忆「cursor 已移除/无独立 plan_review op」已作废）

<!-- MEMORY_FIELDS
{
  "user": "github.com-tyvt-skills",
  "topic": "编排器 op 选型策略",
  "peer_id": "github.com-tyvt-skills",
  "source_extraction_ids": [
    "beb0a9760f194183a312186b500942fd",
    "da5d29411f234140a9b1226662192fdb"
  ],
  "source_extraction_id": "a2db3a6730df41a3af43f4122e55dcfb",
  "version": 5,
  "memory_type": "preferences"
}
-->