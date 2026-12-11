# OpenViking 定时快照任务
Windows 任务计划中负责每日定时执行 OpenViking 数据、记忆与迁移归档快照的任务。
## 配置
- 任务名为 `OpenViking-Memory-Snapshot`，状态为 Ready，每天 03:00 触发，间隔为 1 天。
- 执行命令为 `run-openviking-snapshots.ps1 -Reason scheduled -Push`。
## 覆盖范围
- 串行执行 `snapshot-openviking-data`、`snapshot-openviking-memory`、`snapshot-memory-migration-archive`。
- 三个快照均带 `--commit --push`，git 历史中的 "scheduled" 快照提交集中在 03:00–03:02。
- dsh-mnemon Documents 未被任何现有快照覆盖。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "定时任务",
  "name": "OpenViking 定时快照任务",
  "source_extraction_id": "d2d7ff6910fc41e2a200b0fdca34807f",
  "version": 1,
  "memory_type": "entities"
}
-->