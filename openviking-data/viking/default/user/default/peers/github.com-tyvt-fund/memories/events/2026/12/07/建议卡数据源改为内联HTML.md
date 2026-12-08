# Summary
用户驳回静态服务加HTTP访问的验证方式，确认基金买卖建议卡片的基准数据改为由 Python 直接内联写入 HTML（约7.4KB的JS对象），取消 SQLite 数据源及 sql-wasm.js/.wasm 依赖；前端继续读取内联数据并结合腾讯实时价重算，展示行为不变，仅数据载体从 SQLite 换成 HTML 内联对象。
# 2026-12-07 (Monday) ChatLog:
**user [peer=github.com-tyvt-fund]**: ...处于步骤边界（刚核实完数据源与定时任务事实），可交接。
5 | - **需求发生架构变更**：用户驳回原「静态服务 + http 访问」验证方式，经两轮确认改为「Python 直接写数据到 HTML、取消 SQLite 数据源、保留前端结合实时价重算、保留每日拉数据重生成 HTML 的定时任务」。此变更超出原批准计划范围，原 `approved_sha256=612d68fc...` 计划作废，新会话须出**新计划**并重新送审+人工确认。
6 |
7 | ## 原始目标
8 | - 最初原话：`停掉这个定时任务，改成纯前端实现，数据的问题可以使用sqlite库，历史数据存入sqlite，计算改为纯前端`。
9 | - **最新确认（本跳，覆盖上述数据载体部分）**：
10 |   1. 用户明确：`python直接写入到HTML，取消掉sqlite数据源`。
11 |   2. 计算归属：`保留前端重算`——Python 把基准数据内联进 HTML，前端 JS 读内联数据 + 实时价重算，展示行为与现状一致，仅数据载体从 SQLite 换成 HTML 内联对象。
12 |   3. 定时任务：用户指出「现在有一个每日的定时任务是拉取数据，重新生成HTML的」——即 `schedule-5d62b849-f834-4898-bd0c-36a2a585a6bc`（`每日拉交易数据并重生成HTML`，active，每日 00:00 跑 `python daily_sync_and_regen.py`），**保留不动**。此前删除的盘中建议刷新任务 `schedule-bd88c4df-7b28-4d55-9ead-748f0a10bcf4` **不重建**。
13 | - 完成判定：7 张建议卡双击 HTML 即读内联基准 + 实时价前端重算；...

<!-- MEMORY_FIELDS
{
  "event_name": "建议卡数据源改为内联HTML",
  "goal": "确定内联方案",
  "summary": "用户驳回静态服务加HTTP访问的验证方式，确认基金买卖建议卡片的基准数据改为由 Python 直接内联写入 HTML（约7.4KB的JS对象），取消 SQLite 数据源及 sql-wasm.js/.wasm 依赖；前端继续读取内联数据并结合腾讯实时价重算，展示行为不变，仅数据载体从 SQLite 换成 HTML 内联对象。",
  "ranges": "26-30",
  "source_extraction_id": "4dfcbe7f2fe04509950bd9c929df14e9",
  "version": 1,
  "memory_type": "events"
}
-->