# New 禅道
New Zentao 是用于 DBX schema 检查和写回的 MySQL Zentao 数据库实例。

## 表
- `zt_bug` 字段包括 `id`、`title`、`status`、`severity`、`openedBy`、`openedDate`、`resolvedBy`、`resolvedDate`、`resolution`、`resolvedBuild`、`assignedTo`、`product`、`project` 和 `execution`；它有 `resolvedBuild`，而不是 `build`。
- `zt_story` 有 78 个观察到的列，有 `product`，没有 `project` 或 `execution`；列包括 `parent`、`root`、`path`、`plan`、`status`、`assignedTo`、`openedBy`、`deadline`、`expectedFinishDate`、`expectedBeginDate`、`vision` 和 `deleted`。
- `zt_task` 有 61 列；相关字段包括 `status`、`consumed`、`left`、`estimate`、`finishedBy`、`finishedDate`、`openedBy`、`assignedTo` 和 `assignedDate`。
- `zt_action` 用 `objectType`、`objectID`、`actor`、`action`、`date` 和 `comment` 记录动作和评论。

## 枚举
- Bug 状态流转是 `active` 到 `resolved` 到 `closed`。
- Bug 解决方案是 `bydesign`、`duplicate`、`external`、`fixed`、`notrepro`、`postponed`、`willnotfix` 和 `productized`。
- 任务状态是 `wait`、`doing`、`done`、`closed`、`cancel` 和 `pause`；完成态是 `done`，不是 `finished`。
- 任务动作包括 `finished`、`recordworkhour`、`assigned` 和 `commented`；`commented` 不能替代其他三个动作。

<!-- MEMORY_FIELDS
{
  "category": "database",
  "name": "new_zentao",
  "source_extraction_id": "4a4a1bb3532e4fef98132e327109731a",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "category": "database",
  "name": "new_zentao",
  "source_extraction_id": "4a4a1bb3532e4fef98132e327109731a",
  "version": 1,
  "memory_type": "entities"
}
-->