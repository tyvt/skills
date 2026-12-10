# register-openviking-memory-schedule.ps1（实体记录）
PowerShell 脚本，用于注册或注销 OpenViking 记忆快照的 Windows 计划任务。

## 描述
- 路径：D:\repository\skills\scripts\register-openviking-memory-schedule.ps1
- 注册名为 `OpenViking-Memory-Snapshot` 的计划任务，工作目录 D:\repository\skills
- 自动解析 pwsh，找不到则回退到 powershell.exe
- 调用 runner scripts\run-openviking-snapshots.ps1，参数 -NoProfile -ExecutionPolicy Bypass -File <runner> -Reason scheduled
- 任务设置：StartWhenAvailable、DontStopOnIdleEnd，ExecutionTimeLimit 为 3 小时

## 参数
- -Unregister：注销 `OpenViking-Memory-Snapshot` 任务后立即退出
- -Weekly：触发器改为每周日，默认每天触发
- -At：触发时间，默认 "03:00"
- -Push：给 runner 追加 -Push（commit + push），否则仅 commit
- 任务描述指向 scripts\README-openviking-snapshot.md，说明双快照写入 tyvt/skills

## 关系
- 包装 run-openviking-snapshots.ps1，后者顺序执行 snapshot-openviking-data.mjs 与 snapshot-openviking-memory.mjs
- 注册后输出 runner 路径、jobs（两个 mjs）、schedule 与 git 模式


<!-- MEMORY_FIELDS
{
  "category": "程序",
  "name": "register_openviking_schedule",
  "source_extraction_id": "3fdc3d05c3984aaaac40bb4928c0852f",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "category": "程序",
  "name": "register_openviking_schedule",
  "source_extraction_id": "3fdc3d05c3984aaaac40bb4928c0852f",
  "version": 1,
  "memory_type": "entities"
}
-->