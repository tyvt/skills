---
decision_id: estate-manage/common-framework-8950f3e3-config
source_repo: estate-manage/common-framework
commit_sha: 8950f3e34b24555215cab7a41ee786c9a43d962e
created: 2026-06-10
dedup_key: config:2b6f37c0603f9fc3
memory_type: config
---

# feat(workOrder): 添加工单批量删除功能并统一日期格式化



- 在多个VO类中添加@JsonFormat注解统一日期时间格式化
- 新增BatchDeleteDto用于批量删除请求参数
- 实现工单和分类的批量删除接口和业务逻辑
- 添加canDelete字段控制当前用户删除权限
- 更新bootstrap.yml中的Nacos配置连接信息
- 修改CategoryDto添加status字段支持启停用功能
- 优化订单列表页权限计算逻辑增加删除权限判断

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->