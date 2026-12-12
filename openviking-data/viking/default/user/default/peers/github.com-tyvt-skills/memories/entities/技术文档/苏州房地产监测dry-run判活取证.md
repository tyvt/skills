# extract_decisions 苏州房地产监测 dry-run 监听段判活取证
这是 github.com-tyvt-skills 于 2026-12-12 15:39–15:43（Asia/Shanghai）在决策提取链 dry-run 批次 watchdog 监听段零推进后执行的轻量取证，用于判断是慢仓处理还是假死。

## 监听段与零推进
- watchdog 监听段 TICK 1–8（15:39:44→15:43:14，约 3.5 分钟）完成，全程 parentAlive=True、childAlive=True、单写进程，WATCH_DONE exit code=0。
- 本段 state 零推进：idx=47/total=55、done-dry=47、done-run=1 未变，heartbeatAt 冻结在 2026-12-12T15:34:24+08:00 约 9 分钟，writtenTotal=0，与上跳有推进不同。
- 子进程命令为 `C:\Program Files\Python310\python.exe scripts\memory-pipeline\extract_decisions.py --only 苏州市房地产监测 --dry-run`。

## 取证结果
- 15:43:33 取证：child 25584（python，StartTime 2026-12-12 15:34:24，CPU 3.28125，Responding=True）仍响应。
- dedup 子进程 PID=23484（PPID=25584）运行 `ov search dedup_key:bug_fix:4f3ec28421c64333 --limit 3`，另有 conhost PID=29348（PPID=25584）。
- parent 10472（StartTime 2026-12-12 13:38:29，CPU 4.34375）存活。
- 取证目的为交接前判断零推进属慢仓处理还是假死；dedup ov.exe 子进程活跃，与 hop6 记录的 dry-run dedup ov search 可能 hang 模式一致。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "技术文档",
  "name": "苏州房地产监测dry-run判活取证",
  "source_extraction_id": "d3e0f288b1fb4dc081606c92bcdef9e9",
  "version": 1,
  "memory_type": "entities"
}
-->