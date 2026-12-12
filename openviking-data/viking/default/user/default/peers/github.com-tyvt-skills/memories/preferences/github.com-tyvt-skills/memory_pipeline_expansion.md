- 批量记忆扩展使用可续跑 runner（mempipe-expand-batch3.ps1）：通过追加式进度标记（state JSON 的 phase/status/repo/idx/total/writtenTotal、日志的 `=== run ===` / `=== resume ===` 标记、done-dry 列表）让每次 relay hop 接着上次进度继续，而不是从头重启。
- `extract_decisions.py --dry-run` 对每个决策执行 `ov search` 查重，速度慢（约 2.5 分钟/仓库）但属正常的已知慢路径；反复出现的 ov.exe 子进程配合低 CPU 表示查重正在进行，不是卡死，不要误判为 hang。
- 判断 dry-run 是否推进以实时输出（out lines / 已处理决策数）为准，state 的 heartbeat 与 done-dry 计数可能滞后；dry-run 阶段 writtenTotal 保持为 0。
- 当会话成本超过 150k 上限时，按 handoff 链设计准备转交下一 hop，转交前先确认批量进度并记录 handoff 状态（含日志行与当前时间）。
- watchdog 以 TICK（约 30s 间隔）监听，跟踪 parentAlive/childAlive/done-dry/done-run/writtenTotal 与 state 的 phase/status/repo/idx/heartbeatAt。
- 仓库 `--wait` 落库时冻结约 1min 属正常慢仓（§8）；假死警戒线为冻结 ≥15min 且 dedup 停摆。
- 假死判别查子进程 CPU 增长与 ov.exe dedup 进程树活跃度（如 python→ov.exe→python.exe→ov.exe 链），确认 OV search/dedup 在跑即非假死；不重跑、不另起写进程。
- dedup key 刷新（如 1ba69b→a9a163）也表明 ov search 查重持续推进，可据此确认进程非假死。
- 子进程按仓更换而 respawn 属预期，只要父进程存活即可继续监听剩余 tick。
- 按 §9 第 3 步跑完一段即交接（如 hop43→44）；交接前加载 session-handoff skill、按规范生成交接文档并排程下一跳。
- 写交接文档等落盘改动会触发 orchestrator-gate「先出计划再落盘」：须先 todo_write 列出计划再重试 write 即可；交接文档无生产代码改动时 build-gate 属误报。
- 单仓批量扩展可用 extract_decisions.py --only <仓库名> --wait 针对指定仓库运行（区别于多仓 --cat 模式）；state 用 repo/idx/total/writtenTotal 跟踪单仓进度，done-dry/done-run 分别统计查重与落库数，writtenTotal 为累计写入数。

<!-- MEMORY_FIELDS
{
  "user": "github.com-tyvt-skills",
  "topic": "memory_pipeline_expansion",
  "source_extraction_id": "529b7dff21a745418135f91e6750a4aa",
  "peer_id": "github.com-tyvt-skills",
  "version": 4,
  "memory_type": "preferences"
}
-->