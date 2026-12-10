---
decision_id: estate-manage/data-property-1d5947ff
source_repo: estate-manage/data-property
commit_sha: 1d5947fff0513a6435c8648d4dcd0ec3dd462e83
created: 2026-02-11
dedup_key: f47eeb54c495e8de
---

# refactor(allocation): 重构分摊服务接口和实现



- 移除默认方法实现，改为纯接口定义
- 添加详细的JavaDoc注释说明各个方法功能
- 新增terminateShareAmount终止分摊功能
- 实现维修申请和项目分摊的终止逻辑
- 添加撤销分摊前的支取校验验证
- 优化撤销项目预算和决算分摊的冻结金额处理逻辑
- 修复分摊冻结口径与专户金额的一致性问题


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->