---
audit_status: invalid
last_checked: 2026-11-29T10:44:13+08:00
verdict_note: worktree 路径 D-\repository\太仓物管后端-task2333 不存在（记忆自述2026-11-15即不存在），系任务过程状态死链，无法核对。
---
# 禅道任务 2333
太仓物管后端相关的禅道任务，对应独立的后端 worktree 与数据库核对工作。

## 仓库与路径
- 指定核对的后端 worktree 路径为 `D:\repository\太仓物管后端-task2333`。
- 2026-11-15 该路径在当前会话中不存在，无法进行对应工作树的数据库核对。
- 与任务 2334 的后端工作树不同，不使用 2334 的配置替代，避免核对错工作树。

## 核对状态
- DBX 中没有该任务对应的 Oracle 连接，数据库检查仍卡在路径与连接两项。
- 待用户提供可访问的后端路径，或决定跳过该项数据库核对。

<!-- MEMORY_FIELDS
{
  "category": "zentao_task",
  "name": "zentao_task_2333",
  "source_extraction_id": "6d2d4f7d6b424d6b89c515d66ca55f86",
  "version": 1,
  "memory_type": "entities"
}
-->