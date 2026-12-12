# Ollama embedding 并行度与 OLLAMA_NUM_PARALLEL
github.com-tyvt-skills 在 2026-12-11 排查 Ollama 0.40.16 中 embedding 模型 llama-server 始终以 -np 1 启动、用户级 OLLAMA_NUM_PARALLEL=2 不生效的问题。

## 进程事实
- Ollama 版本 0.40.16；进程树 explorer（11/23 08:33）→ ollama app.exe（PID 13040，11/23 08:33）→ ollama.exe serve（PID 10956，12/11 15:26）→ llama-server.exe（PID 4864，12/11 15:26:25）。
- llama-server 命令行含 --embedding、-c 8192、-np 1、-b/-ub 1024、--context-shift、--keep 4，监听 127.0.0.1:56419；ollama serve 监听 127.0.0.1:11434。
- 用户级 env OLLAMA_NUM_PARALLEL=2 已写注册表（Win32_Environment VariableValue=2，UserName=DESKTOP-0AKGC7K\Administrator）；多次重启 serve（含 Start-Process -Environment）后 llama-server 仍 -np 1。

## 根因调查（未定论）
- 假设一：ollama app.exe 11/23 启动、早于 12/11 设置 env；Windows 在进程创建时捕获环境变量，陈旧 env 传给每个 serve 子进程，故只重启 serve 无效，需重启整条进程树验证。
- 假设二：Ollama 对 embedding 模型可能强制单槽；外部资料 issues #6792「OLLAMA_NUM_PALLEL is invalid for embedding model」、#8778「Parallel processing of embeddings?」、commit de4fc297（reserve slots for embeddings）待读确认。
- 下一步：用 Get-CimInstance Win32_Process 查 serve 实际 env 与 watchdog 是否覆盖，核对 llama-server 真实 -np 后再定论。

## 约束与坑
- 别重复「再次设同样 env + 普通重启」这一无效动作，需换查证方向。
- 相关锚点：start-server.bat:5-13 可注入 env；watch-openviking.ps1:52-64 的 Ensure-Ollama 会重启 ollama，可能覆盖手动启动的 env。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "技术文档",
  "name": "ollama_embedding_parallelism",
  "source_extraction_id": "e36a406ea4c641bd8c94c95e4999f3c6",
  "version": 1,
  "memory_type": "entities"
}
-->