# Summary
2026-12-11，改用编排器真实执行构建时，pwsh 无法启动，报 C:\Program Files\PowerShell\7\pwsh.exe ENOENT（程序或工作目录不存在），当次构建未能执行。
# 2026-12-11 (Friday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: Error: cannot start "pwsh": the program or the working directory does not exist (spawn C:\Program Files\PowerShell\7\pwsh.exe ENOENT)
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: Error: cannot start "pwsh": the program or the working directory does not exist (spawn C:\Program Files\PowerShell\7\pwsh.exe ENOENT)
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: Error: cannot start "pwsh": the program or the working directory does not exist (spawn C:\Program Files\PowerShell\7\pwsh.exe ENOENT)

<!-- MEMORY_FIELDS
{
  "event_name": "pwsh 启动失败",
  "goal": "构建执行受阻",
  "summary": "2026-12-11，改用编排器真实执行构建时，pwsh 无法启动，报 C:\\Program Files\\PowerShell\\7\\pwsh.exe ENOENT（程序或工作目录不存在），当次构建未能执行。",
  "ranges": "27-29",
  "source_extraction_id": "08810c5d60254415b898c5ae74f34dbb",
  "version": 1,
  "memory_type": "events"
}
-->