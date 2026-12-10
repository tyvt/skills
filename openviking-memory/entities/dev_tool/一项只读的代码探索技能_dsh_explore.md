# Dsh-Explore（实体记录）
dsh-explore 是一项只读的代码探索技能，它将 unknown-root 搜索和批量查找委派给 subagents，返回 file:line 命中结果而不修改文件。

## 使用时机
- 未知根目录或未知层级的代码位置（AGENTS.md P0-2：先列出目录，然后使用 glob）。
- 批量检索 3 个或更多相似对象，这需要强制 fan-out。
- 预计至少需要 2 次试错尝试的搜索；agent-guard·exploration 会阻止 main session 的第 3 次同模式尝试。

## 用法
- 基准目录是 C:\Users\Administrator\；相对于它解析相对路径（例如 dsh\skills\dsh-explore），并且仅按需加载所引用的资源。
- Team Lead 场景：使用 spawn_teammate（context: fresh）启动一个只读探索 agent（read/grep/glob/pwsh 只读，无写入或命令执行工具）；prompt 必须说明目标、绝对根目录（不是整个 repo），以及最多 30 行的输出，包含 file:line、一行说明和推荐下一步的窄范围命令；如果未找到任何内容，写“未找到并附上已排除的关键词”并停止盲目搜索。
- 通过 workflow 或多个 teammates 并行分派多个对象，而不是在 main session 中串行处理。
- Orchestrator 场景（无 Team）：使用 orchestrate {op:"full"}，并请求仅定位和返回 file:line 以及摘要，不修改文件。

## 约束
- Subagent 输出最多 30 行；过长的结论会成为新一轮 context pollution。
- main session 在获得行号后使用带 offset/limit 的局部读取，而不是完整读取（agent-guard·exploration 会阻止超过 300 行的完整读取）。
- agent-guard exploration 规则在 subagent 会话中完全豁免（存在 header.parentSession），因此 agents 可以自由试错。

<!-- MEMORY_FIELDS
{
  "category": "dev_tool",
  "name": "dsh_explore",
  "source_extraction_id": "aefe91f12cd54674b79c76a1da943211",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "category": "dev_tool",
  "name": "dsh_explore",
  "source_extraction_id": "aefe91f12cd54674b79c76a1da943211",
  "version": 1,
  "memory_type": "entities"
}
-->