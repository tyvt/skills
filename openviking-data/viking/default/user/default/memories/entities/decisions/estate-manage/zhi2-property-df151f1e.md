---
decision_id: estate-manage/zhi2-property-df151f1e
source_repo: estate-manage/zhi2-property
commit_sha: df151f1efbbd02a06028be107cd1569781878a76
created: 2026-06-17
dedup_key: 993756d0ef9a4fda
---

# refactor(workOrder): 移除前端传递的编码字段改为后端查询

决策背景：命中决策信号 改为。

- 移除 AppOrderAddDto 中的 complexCode 和 facilityCode 字段
- 添加 ComplexService 和 RemoteFacilityService 依赖注入
- 实现后端根据 ID 查询 complexCode 和 facilityCode 的逻辑
- 将查询到的编码信息填充到报修工单 DTO 中
- 确保工单实体中正确设置查询到的编码值

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->