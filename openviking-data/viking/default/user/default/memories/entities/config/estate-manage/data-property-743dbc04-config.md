---
decision_id: estate-manage/data-property-743dbc04-config
source_repo: estate-manage/data-property
commit_sha: 743dbc045999d0855ba48111724da515403ab837
created: 2026-03-09
dedup_key: config:291fb4fcc62a32d1
memory_type: config
---

# refactor(account): 优化账户冻结服务和防重复提交功能



- 添加批量更新账户对象方法 batchUpdateObject
- 移除多余的时间单位导入和相关锁配置参数
- 将账户批量更新逻辑从分配服务中分离
- 在分配控制器中使用 PreventRepeatSubmit 注解替代手动锁控制
- 在资金提取和维修项目控制器中增加防重复提交注解
- 优化分配服务中的小区级别锁控制逻辑
- 简化原子整数声明方式减少冗余包路径

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->