---
decision_id: estate-manage/zhi2-property-b0f173c7-bug_fix
source_repo: estate-manage/zhi2-property
commit_sha: b0f173c78cc44ae5adb3fd4e259dd05805850af6
created: 2026-07-10
dedup_key: bug_fix:9ea297f6e082d538
memory_type: bug_fix
---

# feat(account): 添加有效账户查询功能并优化小程序账户服务



- 在 ITMfAccountService 中新增 listValidByRoomIds 方法用于查询有效账户
- 实现 TMfAccountServiceImpl 中的 listValidByRoomIds 方法并添加数据库查询逻辑
- 在 TMfAccountMapper 中添加 listValidByRoomIds 查询接口和对应的 SQL 映射
- 重构 MiniAppAccountServiceImpl 使用新方法查询有效账户并优化分页逻辑
- 修复小程序账户页面查询时使用房屋 ID 关联账户数据的映射关系
- 优化 MiniAppServiceImpl 中房屋维护统计的账户数据关联方式
- 添加业主身份申请列表按创建时间倒序排序功能
- 修复复杂服务部门 ID 与物业管理区域不一致的数据同步问题
- 更新业主卡申请历史数据的部门 ID 使其与物业管理区域保持一致

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->