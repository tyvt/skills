# 门户run段进程状态取证
这是 github.com-tyvt-skills 于 2026-12-12 10:10（Asia/Shanghai）在多仓库记忆提取管道 run 阶段对仓库门户进行的进程与状态取证，确认父 pwsh 与子 python 存活并按 §9 只读挂载 watchdog、不重跑。

## 运行状态
- state 显示 idx=45/writtenTotal=714，子进程命令行含 `--only 门户 --wait`，处于实际写入阶段。
- 按 §9 判定 runner 健康，不做重跑，改为挂载只读 watchdog 观察。

## 进程拓扑
- 父进程 pwsh PID 10472 存活，ppid 为 35904；其子 python PID 34732 命令为 `C:\Program Files\Python310\python.exe scripts\memory-pipeline\extract_decisions.py --only 门户 --wait`。
- 上层 node.exe PID 35904 与 6560 均 ppid 11904；6560 下另有 pwsh PID 13996。

## Watchdog 探针
- 复用探针脚本读取 TEMP 下 `mempipe-expand-batch3.state.json`、`mempipe-expand-batch3.done-dry.txt`、`mempipe-expand-batch3.done-run.txt`，parentPid=10472。
- 共 8 tick、每 tick 间隔 30 秒，输出 parentAlive/childAlive、done-dry/done-run 计数与 state，末尾打印 WATCH_DONE。
- 已核验 task-watchdog 探针存在（EXISTS）。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "技术文档",
  "name": "门户run段进程状态取证",
  "source_extraction_id": "7e308635896a4b8a8b997b09cc337c56",
  "version": 1,
  "memory_type": "entities"
}
-->