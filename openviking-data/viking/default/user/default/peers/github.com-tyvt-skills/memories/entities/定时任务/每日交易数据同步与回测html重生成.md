# 每日交易数据同步与回测HTML重生成
github.com-tyvt-skills 的每日交易数据同步任务，在 `D:\repository\fund` 运行 `python daily_sync_and_regen.py`。

## 触发与命令
- 每日 00:00（Asia/Shanghai）触发，`DTSTART;TZID=Asia/Shanghai:20261201T000000 / RRULE:FREQ=DAILY`；下次投递 2026-12-12 00:00（Asia/Shanghai）。
- 任务 ID `schedule-5d62b849-f834-4898-bd0c-36a2a585a6bc`，status=active，updatedAt 2026-12-10T16:00:00.763Z，target.kind=new，cwd 为 `D:\repository\fund`，agentPreset=standard。

## 同步行为
- 脚本同步当日市场数据，仅当出现新交易日使 max(trade_date) 推进时才重生成回测 HTML，否则跳过。

## 回报与约束
- 回报同步前/后的 max(trade_date)、是否拉到新数据、是否重生成 HTML、日志路径 `output/daily_sync_and_regen.log`。
- 若命令返回非零，只报告失败原因，不重跑已完成步骤。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "定时任务",
  "name": "每日交易数据同步与回测HTML重生成",
  "source_extraction_id": "2cf81787e771441bb71ccd19928178d7",
  "version": 1,
  "memory_type": "entities"
}
-->