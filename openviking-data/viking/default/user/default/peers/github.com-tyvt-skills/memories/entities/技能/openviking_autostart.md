# openviking-autostart 技能
该 DSH 技能与 OpenViking-Watchdog 互补：会话内本机 OpenViking 不可用时立即恢复服务，不等待依赖 dsh web 在线且延迟数分钟的 Watchdog 计划任务，避免记忆写入和检索被静默丢失。

## 定位与来源
- 资源基址 `C:\Users\Administrator\.`；相对路径 `dsh\skills\openviking-autostart` 解析为 `C:\Users\Administrator\.dsh\skills\openviking-autostart`，引用资源按需加载。
- 属 tyvt/skills 仓库（`D:\repository\skills`），副本 `D:\repository\skills\openviking-autostart\` 含 `SKILL.md` 与 `drill.ps1`；frontmatter 含 name、description，用于 OpenViking 不可用、超时或拒绝连接时自动选择。
- 创建于 2026-11-13，通过 plan_review 73/100，真实停止服务演练 20.9 秒内成功。
- 2026-11-25 通过 junction 链接到 `C:\Users\Administrator\.dsh\skills` 后才生效；此前仓库有 `SKILL.md` 但活动技能目录无链接，自愈路径不可用。
- 同日 `SKILL.md`（3445B）、`drill.ps1`（2201B）已 git add、commit、push 为 commit `e6548862`（2 文件、119 行新增），本地状态已同步 `origin/main`。

## 触发与启动
- 触发：MCP openviking 超时/连接拒绝，或直接健康检查 `http://127.0.0.1:1933/health` 失败；若 openviking-context 缺失，技能只做一次被动 /health 探测，失败才触发以避免误报。
- 探测命令为 `Invoke-WebRequest -Uri http://127.0.0.1:1933/health -TimeoutSec 5 -UseBasicParsing`；`status=="ok"` 结束流程，`OV_DOWN` 记录 `detected_at = Get-Date`。
- 启动复用 `%USERPROFILE%\.openviking\start-server.bat`：先保护 Ollama 11434，仅 1933 端口未监听时启动单实例，日志写入 `%USERPROFILE%\.openviking\server.log`；服务命令为 `C:\Program Files\Python310\Scripts\openviking-server.exe --config %USERPROFILE%\.openviking\ov.conf`。
- 启动命令为 `Start-Process cmd '/c %USERPROFILE%\.openviking\start-server.bat' -WindowStyle Hidden -PassThru`；该进程句柄仅用于失败诊断，不用于终止进程。
- 启动是幂等的：`Get-NetTCPConnection -LocalPort 1933 -State Listen` 发现已监听则跳过；`Global\OpenVikingAutostart` 互斥锁与辅助文件 `%USERPROFILE%\.openviking\.autostart.lock` 进入时创建、退出时删除，防止 Watchdog/其他会话并发启动；互斥锁被占用时只轮询 /health 不再启动实例。

## 等待与失败处理
- 阶段一每 2s 等端口 Listen 最多 60s 以覆盖 Ollama 冷启动；阶段二每 2s 等 /health 的 `status == "ok"` 最多 60s；健康只按 `status == "ok"` 判定，`auth_mode` 不是健康指标。
- 假死为 1933 端口 Listening 但 /health 连续 3 次每 2s 检查失败；重启前保留 `server.log` 尾部 20 行证据，再执行 `taskkill /F /IM openviking-server.exe`；第 1 步后不应出现端口已监听且 /health 正常仍继续启动的情况。
- 超时上报人工处理、不重试；报告包含 Ollama 11434 状态、`$p.HasExited` 与退出码、`server.log` 尾部 20 行，总运行时间上限约 2 分钟。
- 边界：只做健康检查和本机服务拉起，不改代码或配置；互斥锁为 PowerShell Mutex，不是 ov 子命令，`ov lock status` 无效（报 Unknown command）。
- 2026-11-24 `start-server.bat` 第 22 行改为通过 wscript.exe 调用 `start-server-bat-hidden.vbs` 隐藏服务窗口（此前 `start "" /min cmd /c` 会闪窗）；技能复用该 bat 且无窗口，演练中 1933 端口 18 秒恢复 Listen、/health 21 秒恢复 ok，远低于 120 秒上限。
- 2026-12-11 查看的 start-server.bat 当前调用 `start-ovserver-hidden.vbs`（wscript 窗口样式 0，无窗口启动），与 2026-11-24 记录的 `start-server-bat-hidden.vbs` 文件名不同。

## 记录与历史
- 恢复成功后在 try/catch 中写入 OpenViking event memory，字段包括 `detected_at`（检测时间）、`recovered_at`（首次 /health ok）、`duration_ms`（检测到恢复耗时）、`trigger`、`version`。
- `trigger` 取值 `mcp_timeout`、`health_fail`、`context_probe`、`zombie`；`version` 来自 /health；事件记忆写入失败时追加到 `%USERPROFILE%\.openviking\.autostart-history.log`，并把结果标记为未落库。

<!-- MEMORY_FIELDS
{
  "category": "技能",
  "name": "openviking_autostart",
  "peer_id": "github.com-tyvt-skills",
  "source_extraction_id": "07a2f0645a3c43f0909664dea58f6df1",
  "version": 9,
  "source_extraction_ids": [
    "470bb7e856014ce1896dd7a3c7cd5de6",
    "e85a1fd20eee4fb4ae17570cf384d676"
  ],
  "memory_type": "entities"
}
-->