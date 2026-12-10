
- 对必须真正执行 `pwsh` 并返回 exit/stdout/stderr 的命令、构建和本地文件搜索，使用 `orchestrate {op:"full"}`。
- 把 `op:"tool"` 仅视为纯文本处理，不作为执行手段。
- 在请求直接窄命令前，先把执行范围收窄到单个文件或模块。
- 把这条编排器规则当作全局强制规则。
- 编排器审查小改动时，把 diff/关键片段内联进请求；不让编排器读盘，也不对小任务用 op:"full" decompose→dispatch。
- 对本地命令、构建和搜索的真实执行，用 op:"full"（generate_command→security_guard→_run_pwsh 真正运行并返回 exit/stdout/stderr）；把 `op:"tool"` 当作不运行 pwsh 的纯文本处理，不用于命令、构建或磁盘读取。
- 当 orchestrate {op:"full"} 报「编排失败」而 orchestrator-gate 又要求走编排器时，适用「主控直接窄读取」豁免，改用 pwsh 对该单文件精确读取，不做整目录探索，也不放弃读取文档。


<!-- MEMORY_FIELDS
{
  "user": "github.com-tyvt-skills",
  "topic": "orchestrator_usage",
  "source_extraction_id": "7f7eb3911112412b8e0c07cf29567ff3",
  "peer_id": "github.com-tyvt-skills",
  "version": 2,
  "memory_type": "preferences"
}
-->