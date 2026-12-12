# 多仓库记忆提取管道hop16循环守候脚本
github.com-tyvt-skills 于 2026-12-11 落盘并以 pwsh -NoProfile -File 后台启动 $env:TEMP 下的 mempipe-hop16-loop.ps1，用于自动多轮续跑 extract_decisions.py 至 written=0 收敛，闭合 hop17 单批接力断链。

## 部署与配置
- priorGuard=26068（hop15 守候 PID）；$ErrorActionPreference='SilentlyContinue'。
- 脚本/日志/state/批次输出均落在 $env:TEMP：mempipe-hop16-loop.ps1、mempipe-hop16-loop.log、mempipe-hop16-loop.state.json、mempipe-hop16-loop-batch.out 与 mempipe-hop16-loop-batch.err。
- 管道目录 D:\repository\skills\scripts\memory-pipeline，stateFile=extract_state.json，解释器 C:\Program Files\Python310\python.exe。
- HB() 写 lastHeartbeat/status/nextPid/counts；L() 写 HH:mm:ss 时间戳日志。

## 循环逻辑
- Counts()=done_sha.Count+category_done.Count 读 extract_state.json，缺文件或异常返回 -1。
- WriterAlive() 查 Win32_Process 中 CommandLine 含 extract_decisions.py 的 python.exe。
- 阶段1：当 PID 26068 存活或 WriterAlive 时每30s记「phase1 wait 30s, prior guard or writer alive」并 HB 'phase1-wait-prior'，清空后 HB 'phase1-clear'。
- 阶段2：每轮 Start-Process python（--cat bug_fix,bug_root_cause,config,deploy_env --wait --limit 25，cwd=scripts\memory-pipeline）后每30s HB 'batch-running'；after<=before 判 written=0 → HB 'converged' 并 exit 0，否则 HB 'batch-done' 后 sleep 5。

## 运行日志与诊断
- 2026-12-11 19:45:49–19:49:19 每30s日志均为「phase1 wait 30s, prior guard or writer alive」，阶段1 仍在等 PID 26068 与 writer 退出。
- 2026-12-11 22:18:23 心跳 status=phase1-wait-prior、nextPid=null、counts=2712；与19:45日志相同，阶段1等待旧写进程/writer退出仍未结束。
- 日志被 token-guard 截断：logRef=e34a8f14cd0e4b92a888e13050c7e8fc，需 p0_log_read 窄读（2000字符/40行）。
- 阶段1 设计意图：先确认旧写进程退出，严禁并发第二个写进程覆盖 extract_state.json。

<!-- MEMORY_FIELDS
{
  "category": "技术文档",
  "name": "多仓库记忆提取管道hop16循环守候脚本",
  "source_extraction_id": "049450d0cfaa4882b69506fb1732859c",
  "peer_id": "github.com-tyvt-skills",
  "version": 2,
  "memory_type": "entities"
}
-->