- 新会话先读第 5 节 chain meta 与第 4 节未完成项，回报目标与待办；续建不重跑 verify.py。
- 探索先派只读子代理；主会话裸 grep/glob 工作区根会被 agent-guard 拦。
- pwsh 裸 Get-ChildItem -Recurse 全树扫会被拦，使用窄 pwsh/pattern、单层 -Filter 或 glob 到具体子目录。
- 复合 PowerShell 内联 @{}... 管道给 ConvertTo-Json 易解析报错；复杂请求体写成临时 .ps1 再执行。
- 查进程 CommandLine 时勿用 $pid 作循环变量名：PowerShell 中 $PID 是只读内置变量，赋值会报 WriteError: Cannot overwrite variable PID because it is read-only or constant；改用 $procId 等别名。

<!-- MEMORY_FIELDS
{
  "user": "github.com-tyvt-skills",
  "topic": "技能A/B工作区探索约束",
  "source_extraction_id": "049450d0cfaa4882b69506fb1732859c",
  "peer_id": "github.com-tyvt-skills",
  "version": 2,
  "memory_type": "preferences"
}
-->