# OpenViking 快照备份
`run-openviking-snapshots.ps1` 是负责快照并 git 推送 OpenViking 记忆数据的封装脚本。

## 审计与调度归属
- 审计状态 valid，最后核查 `2026-11-28T11:33:57+08:00`；已核实 `skills/scripts/run-openviking-snapshots.ps1` 与 `skills/scripts/snapshot-memory-migration-archive.mjs` 存在。
- OpenViking 记忆与数据快照由 Windows 任务计划程序管理，不依赖 DSH 定时任务；git 日志中每日 03:00 的 scheduled 快照提交来自该 Windows 任务，前端周报、每日交易数据、记忆消费层日检、OpenViking 错误记忆每周修正队列、每日禅道工时日志等 DSH active 定时任务均非快照。
- 任务 `OpenViking-Memory-Snapshot` 状态 Ready，触发器自 `2026-11-07T03:00:00+08:00` 起每日 03:00（DaysInterval=1，Enabled=True），以 `-Reason scheduled -Push` 运行。
- Git remote 为 `tyvt/skills.git`，node v22.23.2 可用；观测目录含 `D:\repository\skills\openviking-autostart`、`D:\repository\skills\openviking-data`、`D:\repository\skills\openviking-memory`。

## 封装行为
- 执行命令行：`powershell.exe -NoProfile -ExecutionPolicy Bypass -File "D:\repository\skills\scripts\run-openviking-snapshots.ps1" -Reason scheduled -Push`；每次运行日志写到 `%TEMP%\openviking-snapshot\<timestamp>.log`。
- `run-openviking-snapshots.ps1` 依次调用 data/memory/archive 脚本并支持 `--commit`/`--push`；2026-11-09 增加的第三步运行 `scripts/snapshot-memory-migration-archive.mjs`。
- 镜像 `data/viking/default/user/default/`、`data/vectordb/`、`backend_meta.json` 到 `skills/openviking-data/`，使用 robocopy `/MIR` 守卫与记忆 `.md` 零填充保护。
- 复制 vectordb 前临时停止 `openviking-server`、必要时拉起 Ollama、轮询 1933 监听。
- `--commit --push` 时只 `git add openviking-data`，提交信息 `chore(openviking-data): 全量快照 N files (reason)`，并带重试推送 `origin main`。

## 已知问题与修复
- 2026-11-09 push-success 检测假阴性：快照与本地提交 `c9a15051` 已作为 `origin/main` `d1e022e9` 的祖先到达 GitHub，但脚本仍报 push 失败 EXIT 1。
- 曾为复制 vectordb 停掉 OpenViking，仅 `if ($wasRunning)` 时经 `Start-OpenVikingIfDown` 重启，未起 Ollama 也未验证服务，导致 OV 从 2026-11-09 停到 16:58 看门狗才恢复。
- 2026-11-09 在提交 `0c12dc40`、分支 `fix/ov-snapshot-restart` 加固并 ff 合并到 main：停止时等 1933 释放，启动按 `start-server.bat` 拉起 Ollama 并轮询 1933 监听、失败写清楚错误，看门狗仅作兜底。

## 脚本清单与注册
- `D:\repository\skills\scripts\` 下 4 个快照脚本：`snapshot-openviking-memory.mjs`（own only，输出 openviking-memory）、`snapshot-openviking-data.mjs`（整树含 peers，输出 openviking-data）、`snapshot-memory-migration-archive.mjs`、`snapshot-openviking-data-safe.mjs`。
- `register-openviking-memory-schedule.ps1` 用 `-Push` 注册每日提交并推送的任务；不带 `-Push` 时注册为仅每日提交。
- 带 `-Weekly -At "02:30" -Push` 注册每周日 02:30 推送。
- 带 `-Unregister` 时删除该任务。

<!-- MEMORY_FIELDS
{
  "category": "program",
  "name": "openviking_snapshot",
  "source_extraction_id": "168c33249fa34eef9113ee40d6dbcebf",
  "source_extraction_ids": [
    "0d9b4de225f54aaeac80e1d362875eb7",
    "d39df88339f2443bbed625add1cc6deb"
  ],
  "version": 10,
  "memory_type": "entities"
}
-->