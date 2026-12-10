---
decision_id: estate-manage/zhi2-property-6b04611b
source_repo: estate-manage/zhi2-property
commit_sha: 6b04611b7ea54b98b6372a7f91abd8e12d9cb9b0
created: 2026-06-23
dedup_key: 5b4619ea8bbdbe5f
---

# feat(workOrder): 添加工单待评价状态和满意度评价功能



- 新增工单状态6-待评价，扩展订单状态枚举
- 更新多个VO类中的工单状态描述文档
- 修改评价权限逻辑，从已关闭状态改为待评价状态可评价
- 在满意度评价服务中添加工单状态更新和进度记录创建
- 添加评价进度类型和相关常量定义
- 更新数据库表结构注释和字典数据配置

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->