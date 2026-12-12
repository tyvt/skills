---
decision_id: estate-manage/data-property-e08f0098-config
source_repo: estate-manage/data-property
commit_sha: e08f00986baba47e525b49b316145821b1b00356
created: 2026-08-05
dedup_key: config:a59d6c7d5ec93c50
memory_type: config
---

# perf(import): 优化Excel导入服务的大批量数据查询性能



- 在BuildingExcelImportServiceImpl中实现IN查询分批处理，避免超大IN列表
- 在HouseExcelImportServiceImpl中重构查询逻辑，添加listByBatches通用方法
- 在ProjectImportServiceImpl中优化社区和项目名称查询，避免全表加载
- 在UnitExcelImportServiceImpl中实现分批查询项目、楼幢和单元数据
- 设置IN查询批次大小为500，防止数据库查询超时和内存溢出
- 仅加载Excel中实际出现的数据，减少不必要的数据库查询和内存占用

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->