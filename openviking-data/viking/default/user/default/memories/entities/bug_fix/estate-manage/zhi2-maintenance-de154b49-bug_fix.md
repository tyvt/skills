---
decision_id: estate-manage/zhi2-maintenance-de154b49-bug_fix
source_repo: estate-manage/zhi2-maintenance
commit_sha: de154b49045b69a50e78b4eeb127cbe93e60f9ad
created: 2026-01-16
dedup_key: bug_fix:f4bfa3aa97588401
memory_type: bug_fix
---

# feat(allocation): 完善维修资金分配服务并优化账户冻结金额处理



- 在AllocationServiceImpl中添加事务注解确保数据一致性
- 为预算和决算业务类型添加todo标识以完善业务逻辑
- 移除临时账户列表注释，优化代码可读性
- 在其他业务类型分支后添加异常抛出以增强错误处理
- 替换批量冻结方法为批量更新冻结金额方法
- 在FeeCustomType实体类中新增业务编码和费用金额字段
- 更新FeeCustomTypeDto数据传输对象以匹配实体类变更
- 新增批量更新账户冻结金额服务接口和实现方法
- 实现账户冻结金额批量增量更新的数据访问层方法
- 配置MyBatis映射文件中的批量更新SQL语句
- 在数据库初始化脚本中为费用类型表添加新字段和注释

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->