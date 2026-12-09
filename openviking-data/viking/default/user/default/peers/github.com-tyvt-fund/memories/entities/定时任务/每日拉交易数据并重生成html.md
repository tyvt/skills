# 每日拉交易数据并重生成HTML
这是投资推送项目的 DSH 每日定时任务，用于同步交易数据并在数据推进时重生成回测 HTML。
## 配置
- 任务 ID：`schedule-5d62b849-f834-4898-bd0c-36a2a585a6bc`。
- 触发规则：`DTSTART;TZID=Asia/Shanghai:20261201T000000`，`RRULE:FREQ=DAILY`，每日 00:00（Asia/Shanghai）触发。
- 运行模式：DSH `dsh-schedule-task` 的 `new` 模式，每天新建会话；cwd 为 `D:\repository\fund`，agentPreset 为 `standard`。
- 可见性与状态：Web 列表可见；截至 2026-12-08 为 active，下一次本地运行为 2026-12-10 00:00 +08:00，最近投递为 2026-12-08 16:00:05.569 UTC。
## 数据处理
- “12:00”表示抓取刚结束的当天；00:00 抓取前一天；实现未硬编码日期。
- 仅当出现新交易日、`max(trade_date)` 推进时才重生成回测 HTML，否则跳过。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "定时任务",
  "name": "每日拉交易数据并重生成HTML",
  "source_extraction_id": "ebe2f5af3ff047a8866db7553652210e",
  "version": 1,
  "memory_type": "entities"
}
-->