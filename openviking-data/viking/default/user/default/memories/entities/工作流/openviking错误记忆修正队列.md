# OpenViking 错误记忆修正队列
OpenViking 错误记忆每周修正队列自动清理和覆盖待修正记忆，用户已确定删除与覆盖无需人工确认。

## 排程配置
- 排程 `schedule-e158e236-2411-4179-a5c8-b2ab9d932f07` 状态 active，标题“OpenViking 错误记忆每周修正队列”，工作区 `D:\repository\skills`，agentPreset 为 standard。
- `rrule` 为 `DTSTART;TZID=Asia/Shanghai:20261213T030000`、`RRULE:FREQ=WEEKLY;BYDAY=SU`；本地目标时间为 2026-12-13T03:00:00+08:00。
- 上次更新为 2026-12-10T02:27:27.434Z。

## 处理流程
- 每周运行 `python scripts/memory_correction.py process`。
- 脚本全自动处理 pending 条目：自愈→哈希校验→delete 用 `ov rm` / overwrite 用 `ov write`→回读验证→清空 pending。
- 删除和覆盖无需人工确认。
- 回报 `done/failed/refuse/pending_left` 计数与 `audit_log` 路径；若返回非零，只报告失败原因，不重跑已完成步骤，不改动脚本。


<!-- MEMORY_FIELDS
{
  "category": "工作流",
  "name": "OpenViking错误记忆修正队列",
  "source_extraction_id": "b23afd85619a47a18cbe3cee586b55cf",
  "version": 1,
  "memory_type": "entities"
}
-->