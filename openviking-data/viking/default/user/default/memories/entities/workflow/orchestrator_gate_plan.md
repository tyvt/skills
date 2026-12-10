
# Orchestrator Gate 先出计划再落盘规则
全局编排器门禁（orchestrator gate）会阻止会话中的第一次文件写入改动，直到先通过 todo_write 产出书面计划。

## 规则
- 2026-12-08，一次尝试写入 D:\repository\苏住房防汛C端\.tmp-browser-repro.sh 的操作被拦截，提示 [orchestrator-gate] 编码/样式改动必须先出计划，再落盘（"coding/style changes must produce a plan before landing"）。
- 该门禁要求在重试编辑前先调用 todo_write，传入一个 todos 列表（每项的 content 与 status 取值如 in_progress/pending）；多步骤改动应把各步骤标为 in_progress/pending。
- 作用范围是全项目且与 cwd 无关：任何项目、任何 cwd 都需要在会话中第一次落盘改动前先出计划。

## 实践
- 该会话的应对是在任何文件改动前先创建一个 6 项待办清单（6 项 pending、1 项 in_progress）。
- 临时产物不应写进项目树内；被拦截的写入目标就是仓库根目录下的 .tmp-browser-repro.sh 文件。


<!-- MEMORY_FIELDS
{
  "category": "workflow",
  "name": "orchestrator_gate_plan",
  "source_extraction_id": "75c47ab555fd4bdb9394e44a5b6d9c77",
  "version": 1,
  "memory_type": "entities"
}
-->