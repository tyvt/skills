# 多仓库记忆提取管道hop15守候脚本
github.com-tyvt-skills 的 mempipe-hop15-guard.ps1 是 42 行 PowerShell 单批接力守候脚本：等 PID 4328 退出后启动一批 extract_decisions.py，batch-done 即退出，无法自判 written=0。

## 文件与配置
- 全文路径 C:\Users\Administrator\AppData\Local\Temp\mempipe-hop15-guard.ps1（即 $env:TEMP\mempipe-hop15-guard.ps1）；$ErrorActionPreference='SilentlyContinue'。
- state 为 $env:TEMP\mempipe-hop15-guard.state.json，日志为 $env:TEMP\mempipe-hop15-guard.log，批次 stdout/stderr 为 $env:TEMP\mempipe-hop15-batch.out 与 $env:TEMP\mempipe-hop15-batch.err。
- 管道目录 D:\repository\skills\scripts\memory-pipeline；解释器 C:\Program Files\Python310\python.exe。
- HB($status,$nextPid) 把 lastHeartbeat（yyyy-MM-dd HH:mm:ss）/status/nextPid 写回 state；L($m) 写 HH:mm:ss 时间戳日志。
- 2026-12-11 19:26:03 以 pwsh -NoProfile -File 后台启动（guard PID 26068）；属单批接力，需 hop16 loop 自判 written=0 才能闭合链路。

## 接力流程
- 启动即 L 'guard start, waiting PID 4328'、HB 'waiting-4328' $null；while (Get-Process -Id 4328 -ErrorAction SilentlyContinue) 每30s L 'wait 30s, PID 4328 alive' 并 HB 'waiting-4328' $null。
- PID 4328 退出后 L 'PID 4328 exited, launching next batch'、HB 'launching-next' $null，并 Set-Location $pipe。
- Start-Process -FilePath $py：extract_decisions.py --cat bug_fix,bug_root_cause,config,deploy_env --wait --limit 25，带 -RedirectStandardOutput $out、-RedirectStandardError $err、-PassThru、-WindowStyle Hidden。
- L "next batch launched pid=$($proc.Id)"、HB 'next-running' $proc.Id；while (-not $proc.HasExited) 每30s HB 'next-running' $proc.Id 并 L "next batch running pid=$($proc.Id)"。
- 进程退出后 L "next batch done pid=$($proc.Id)"、HB 'batch-done' $proc.Id 结束；不循环、不自判 written=0，链路在下一批后中断。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "技术文档",
  "name": "多仓库记忆提取管道hop15守候脚本",
  "source_extraction_id": "87d9c6a91a714b47960a0ef688c1dd75",
  "version": 1,
  "memory_type": "entities"
}
-->