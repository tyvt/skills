# 多仓库记忆提取管道扩仓 hop28 交接
github.com-tyvt-skills 于 2026-12-12 接续 hop28：只读复核存活 runner、复用只读 watchdog 监听一段并交接 hop29，未重跑也未另起写进程。

## hop28 监控与状态
- 开局 job_list 无后台 job（hop27 watchdog pwsh-f98acb80672744c0 已随会话消失）；state=status:running/phase:dry/idx:31/repo:昆山市民/hb:14:43:15/writtenTotal:0、done-dry=31/done-run=1，父 pwsh PID 10472、子 python PID 4924（`--only 昆山市民 --dry-run`）。
- 存活则不另起并行写进程；复用只读探针 $env:TEMP\mempipe-hop27-probe.ps1，后台 job pwsh-edce574b851f46f0（8 tick×30s）。
- TICK 1–8（14:49:13→14:52:44）全程 parentAlive/childAlive；TICK4（14:50:43）跨仓推进：昆山市民 dry 完成→idx=32 榆林G、hb=14:50:18、done-dry 31→32、子 python 切 PID 31024（`--only 榆林G --dry-run`）。
- job 正常 WATCH_DONE exit=0；本跳末父 10472 存活、state=idx:32 榆林G/hb:14:50:18/writtenTotal=0，done-dry.txt 32 行、done-run.txt 1 行；全程单写进程、无重跑；未构建/测试（不改动项目代码、build-gate 非前端误报）。
- 按 §9.3 交接 hop28→29（chain_id 不变、不写 maxHops）；交接文档 D:\plan\skills\HANDOFF-CHAIN-多仓库记忆提取管道扩仓-hop28-20261212-1452.md（40 行）。

## 本跳记录的额外坑
- orchestrate 需绝对 workdir；pwsh 中文 UTF8 输出乱码需按 GBK/Default 读；write 首落地须先 todo_write；pwsh 内 "$i: ..." 须写 "{0}: {1}" -f $i,...。

<!-- MEMORY_FIELDS
{
  "category": "技术文档",
  "name": "多仓库记忆提取管道扩仓hop28交接",
  "source_extraction_id": "8d4ff06359c94180ba054acc1c8f1a7e",
  "peer_id": "github.com-tyvt-skills",
  "version": 2,
  "memory_type": "entities"
}
-->