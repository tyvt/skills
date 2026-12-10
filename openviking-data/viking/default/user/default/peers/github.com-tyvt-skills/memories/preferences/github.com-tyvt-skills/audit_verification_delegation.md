
- 在审计开始时确认编排器能力，并在可用时使用并行验证批次，同时把结果生成与写回保留在主会话掌控之下。
- 若编排器快路径被拒或失败，直接运行筛选脚本，不要反复重试同一种形态。
- 若编排器子代理缺少原生仓库工具或 OpenViking MCP 访问，则把代码验证留在主会话，用批量并行工具调用完成。
- 若用编排器子代理做代码验证，让它们直接写 UTF-8 结果文件，避免把大量证据加载进主上下文。
- 对大型多仓验证，优先用确定性的单遍脚本验证，而非编排器或模型池扇出；`op:tool` 无法运行 pwsh，故使用 `op:full`。
- 编排失败时改用不同的本地证据收集方式，不要重试同一种编排形态。
- 当构建门禁仅由缓存目录中的审计脚本触发时，视其为误报；不要把缓存脚本当作项目源码，也不要重建项目基线。
- 在生成的验证脚本中，避免原始字符串结尾的反斜杠以及 f-string 表达式内的反斜杠；插值或格式化前预先计算含反斜杠的路径。


<!-- MEMORY_FIELDS
{
  "user": "github.com-tyvt-skills",
  "topic": "audit_verification_delegation",
  "source_extraction_id": "45607c3696cb42cebf8db0fb857cd4b4",
  "peer_id": "github.com-tyvt-skills",
  "version": 2,
  "memory_type": "preferences"
}
-->