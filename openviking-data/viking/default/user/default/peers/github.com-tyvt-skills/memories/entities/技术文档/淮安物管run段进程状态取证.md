# 淮安物管run段进程状态取证
这是 github.com-tyvt-skills 于 2026-12-12 17:44（Asia/Shanghai）在多仓库记忆提取管道 run 阶段对仓库淮安物管进行的进程与状态取证，确认单写进程存活且处于实际写入中。

## 运行状态
- state 显示 phase=run、status=running、repo=淮安物管、idx=36/total=55、writtenTotal=558。
- heartbeatAt 为 2026-12-12T17:44:50.5032011+08:00。
- 本段处于 run（实际写）阶段，writtenTotal=558 表明写入已发生，与 dry-run 段（writtenTotal=0）不同。
- 临时目录 TEMP 为 C:\Users\ADMINI~1\AppData\Local\Temp。

## 进程拓扑
- 父进程 pwsh PID 10472，StartTime 为 2026-12-12 13:38:29。
- 子进程 python PID 35664（父 10472），命令为 `C:\Program Files\Python310\python.exe scripts\memory-pipeline\extract_decisions.py --only 淮安物管 --wait`。
- 另有 openviking-server PID 27560（父 37432）与 ov search PID 12636（父 37308），后者搜索 dedup_key :bug_fix:fce312f44fb1d5f8 --limit 3。

## 脚本报错
- done-dry/done-run 的 Write-Output 语句在 PowerShell 中使用内联 `if` 表达式，报“The term 'if' is not recognized as a name of a cmdlet”。
- 报错分别出现在第 7、8 行（done-dry 与 done-run），导致这两处状态输出失败。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "技术文档",
  "name": "淮安物管run段进程状态取证",
  "source_extraction_id": "c4c15a887bd744faa4871f1d13f23f54",
  "version": 1,
  "memory_type": "entities"
}
-->