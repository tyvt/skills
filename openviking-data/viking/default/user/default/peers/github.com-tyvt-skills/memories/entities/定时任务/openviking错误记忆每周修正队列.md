# OpenViking错误记忆每周修正队列
github.com-tyvt-skills 的每周定时任务，在 `D:\repository\skills` 运行 `python scripts/memory_correction.py process` 自动处理 OpenViking 错误记忆修正队列。

## 触发与配置
- 每周日 03:00（Asia/Shanghai）触发，自 2026-12-13 起；rrule `DTSTART;TZID=Asia/Shanghai:20261213T030000 / RRULE:FREQ=WEEKLY;BYDAY=SU`。
- 任务 ID：`schedule-e158e236-2411-4179-a5c8-b2ab9d932f07`，status=active，updatedAt 2026-12-10T02:27:27.434Z。
- target.kind=new，cwd 为 `D:\repository\skills`，agentPreset=standard；下次投递 2026-12-13 03:00（Asia/Shanghai）。

## 执行流程
- 全自动处理 pending 条目：自愈→哈希校验→delete 用 `ov rm` / overwrite 用 `ov write`→回读验证→清空 pending。
- 用户已定调删除+覆盖无需人工确认。

## 回报与约束
- 回报命令输出：done/failed/refuse/pending_left 计数与 audit_log 路径。
- 若返回非零，只报告失败原因，不重跑已完成步骤，不改动脚本。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "定时任务",
  "name": "OpenViking错误记忆每周修正队列",
  "source_extraction_id": "b017d124df904173957ca79b7c9c5c4f",
  "version": 1,
  "memory_type": "entities"
}
-->