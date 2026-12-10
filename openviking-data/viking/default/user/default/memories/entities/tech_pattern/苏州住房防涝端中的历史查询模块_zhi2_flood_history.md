# 记录 zhi2-flood-history（实体记录）

---
audit_status: valid
last_checked: 2026-11-28T22:17:04+08:00
verdict_note: flood.ts 含 inspectionRowToRecord/fetchHistoryRemote/countHistory/STAGE(pre2,mid3,post4)，映射属实
---
# zhi2-flood-history
苏州住房防涝 C 端 H5 中的历史查询模块 `src/stores/flood.ts`，负责远程巡检记录列表、计数和详情。

## 模块结构
- `fetchHistoryRemote` 调用 `../utils/request` 中的 `request`；使用 `{ raw: true }` 时，客户端返回原始分页 `{ rows, total }`
- `countHistory` 根据获取到的 rows 计算各 status 的数量
- `getRecordAsync`（详情页）在第 464 行通过 `inspectionRowToRecord` 将 row 映射为 record
- `inspectionRowToRecord` 是列表视图和详情视图共用的映射

## 关键映射
- `STAGE: { pre: '2', mid: '3', post: '4' }` 将巡检阶段映射到 `inspectionStage` 参数（pre=2、mid=3、post=4）
- `KIND_BY_STAGE` 将阶段反向映射到 record 的 `kind`
- `bizState` 映射到 `status`；列表和详情共用相同的 `bizState`→`status` 映射和筛选分离逻辑

## 测试
- remote-mode 测试通过 mock `request` 锁定 `bizState`→`status` 映射以及列表/详情筛选分离逻辑

<!-- MEMORY_FIELDS
{
  "category": "tech_pattern",
  "name": "zhi2_flood_history",
  "source_extraction_id": "27e5be11847d4ae6a086674ed801460c",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "category": "tech_pattern",
  "name": "zhi2_flood_history",
  "source_extraction_id": "27e5be11847d4ae6a086674ed801460c",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "category": "tech_pattern",
  "name": "zhi2_flood_history",
  "source_extraction_id": "27e5be11847d4ae6a086674ed801460c",
  "version": 1,
  "memory_type": "entities"
}
-->