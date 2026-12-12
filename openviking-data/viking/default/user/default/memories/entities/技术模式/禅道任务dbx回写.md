# 禅道任务DBX回写
task 工单回写有「三要素」硬约束：不能只留 `commented` 备注，必须完成 + 填工时 + 指派创建人；`zentao-resolve.mjs` 全程操作 `zt_bug`/`objectType='bug'`，不支持 task，新建专用 `.mjs` 属代码改动需 plan_review + 人工确认。

## 三要素与字段
- task 回写只操作 `zt_task`：完成设 `status='done'`（真实枚举 `wait/doing/done/closed/cancel/pause`，完成不是 `finished`），写 `finishedBy`/`finishedDate`，`left=0`、`consumed` 已填；表 `zt_task` 共 61 列。
- 填工时更新 `zt_task.consumed`/`left`/`estimate`，明细写 `zt_taskestimate(task,date,left,consumed,account,work,order)`，`account` 为操作人、`work` 为工作内容，动作 `recordworkhour`。
- `zt_taskestimate` 共 8 列（id/task/date/left/consumed/account/work/order）；`left` 是 SQL 保留字，SQL 里必须用反引号包住，否则报 ERROR 1064 语法错。
- 指派创建人写 `assignedTo = openedBy`（即便当前已相等也显式写），`assignedDate` 同步；`zt_action`（`objectType='task'`）动作有 `finished`、`recordworkhour`、`assigned`，`commented` 不能替代三要素。
- 事务内按附录 A 做 UPDATE + INSERT，提交前 SELECT 复核 `status/consumed/left/assignedTo` 已落库后再 commit。
- 查列用 `information_schema.COLUMNS`（无 `ALL_TAB_COLUMNS`）；`zt_task` 用 `name` 列而非 `title`（SELECT `title` 会 ERROR 1054 Unknown column 'title'），且没有 `product` 列（SELECT `product` 会 ERROR 1054），project/execution 直接取任务行。

## 批量与进度
- 批量预分配 task ID 前先 `SELECT MAX(id) FROM zt_task`；2026-11-25 基线为 2805，已预分配 2806-2901，不一致时重跑生成脚本。

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "禅道任务DBX回写",
  "source_extraction_id": "5bbc6ca0a0c44e68816a1d2249acfa26",
  "version": 2,
  "memory_type": "entities"
}
-->