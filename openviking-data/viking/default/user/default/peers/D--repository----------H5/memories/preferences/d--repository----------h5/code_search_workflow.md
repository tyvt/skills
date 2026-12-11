- 在该工作区避免在 git 仓库根或宽泛 src 目录使用 grep/glob；应缩小到具体子目录，并只用一个 include glob，如 `*.{ts,vue}`。
- 目标目录未知时，先用 `mcp__openviking__search`（`mode=context`、`detail=abstract`）定位文件。
- 根目录未知、跨模块检索或一次处理至少 3 个对象时，先派发只读 `dsh-explore` 子代理；主会话只收集 `≤30` 行结论，并用本地 offset/limit 读取细节。
- 真正执行命令、构建或大目录检索时使用 `orchestrate {op:"full"}`；`op:"tool"` 只做文本处理，不会运行 PowerShell。


<!-- MEMORY_FIELDS
{
  "user": "D--repository----------H5",
  "topic": "code_search_workflow",
  "source_extraction_id": "71f102ae6c6e434f991b7a7733aac93c",
  "peer_id": "D--repository----------H5",
  "version": 2,
  "memory_type": "preferences"
}
-->