---
decision_id: estate-manage-v3/data-property-aebb2340-bug_fix
source_repo: estate-manage-v3/data-property
commit_sha: aebb2340f0b293e1e59df3f0a4c866c09b157e8e
created: 2026-03-24
dedup_key: bug_fix:c87a211fc61b0961
memory_type: bug_fix
---

# fix(company): 优化权限规则和查询条件，调整依赖注入



- 修改公司数据权限规则，使用字段名替代类引用
- 在公司记录查询中新增 notIn 条件过滤
- 增加公司记录分页接口实现
- 调整数据范围管理器中部分依赖注入为延迟加载
- 更新项目启动主类扫描包范围，加入 com.zhishu.common 包
- 清理冗余导入，优化链式调用条件判断

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->