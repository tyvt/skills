# 多仓库记忆提取管道扩仓 batch2
github.com-tyvt-skills 的扩仓 batch2 覆盖门户、苏住房和太仓系 12 仓，于 2026-12-12 13:20:31 全部完成且 writtenTotal=222。

## 启动与中途状态
- hop7 起核查 `NO_WRITER_PROCESS` 并确认 CLI `--only/--wait`，新建 12 仓正式写批次 runner `$env:TEMP\mempipe-expand-batch2.ps1`，含 600s 超时保护防 `ov search` 卡死。
- 后台启动写进程 job `pwsh-a38120da5c874b93`；2026-12-12 12:44:39 状态 repo=门户、idx=1/total=12、writtenTotal=0，随后正式批次运行。
- hop11 从 idx=6/12 接手，起 watchdog `pwsh-778226d242304775`，采用单次阻塞等待收口 batch2，避免多跳空耗。
- 2026-12-12 13:08 中途状态为 running、repo=太仓一网通办H5、idx=9/total=12、writtenTotal=142，剩 3 仓未跑；该心跳仅仓边界更新，远未到 600s，判定未卡死、不重跑。
- writer PID 12836 于 2026-12-12 13:06:16 创建且存活；hop11 阶段 failed.txt 为空。

## 最终结果
- 2026-12-12 12:44:39 至 13:20:31，12 仓全部 exit=0、verify_failed=0，BATCH_DONE writtenTotal=222。
- 门户 written=20 skipped=24（12:44:39）、门户H5 written=14 skipped=2（12:47:24）、门户后端 written=8 skipped=45（12:49:40）。
- 苏住房C written=20 skipped=103（12:50:59）、苏住房G written=20 skipped=64（12:53:53）、苏住房后端 written=20 skipped=87（12:56:51）。
- 苏住房防汛C端 written=20 skipped=4（13:00:34）、太仓G written=20 skipped=71（13:03:01）、太仓一网通办H5 written=20 skipped=24（13:06:16）。
- 太仓存量房 written=20 skipped=404（13:10:05）、太仓物管 written=20 skipped=107（13:16:43）、太仓物管后端 written=20 skipped=23（13:20:31）。

## 跨进程坑
- 心跳推进为 idx6 苏住房后端 writtenTotal=82（12:56:51）→ idx7 苏住房防汛C端 102（13:00:34）→ idx8 太仓G 122（13:03:01）→ idx9 太仓一网通办H5 142（13:06:16）。
- hop11 已完成 8/12 仓：门户、门户H5、门户后端、苏住房C、苏住房G、苏住房后端、苏住房防汛C端、太仓G，均 exit=0、verify_failed=0。
- `Get-Job` 不能把字符串 ID `pwsh-778226d242304775` 转为 Int32（会话切换）；跨进程后台 job 须用 `job_output` 读，pwsh 新进程看不到上一进程 job。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "技术文档",
  "name": "多仓库记忆提取管道扩仓batch2",
  "source_extraction_id": "51248aaf089543878adbe8f4261688e6",
  "version": 1,
  "memory_type": "entities"
}
-->