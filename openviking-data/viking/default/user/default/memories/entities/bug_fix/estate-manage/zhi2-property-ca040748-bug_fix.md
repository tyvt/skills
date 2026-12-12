---
decision_id: estate-manage/zhi2-property-ca040748-bug_fix
source_repo: estate-manage/zhi2-property
commit_sha: ca0407488ed00a327e7abadf625591f648f66a3d
created: 2026-07-02
dedup_key: bug_fix:a1ef3f7add298737
memory_type: bug_fix
---

# feat(workOrder): 工单系统功能增强与权限控制优化



- 修改物业描述从"物业/物管会/业委会"为"物业"
- 在OrderDetailVo中新增canReply、canTransfer、canUrg、canComplete、canReject权限字段
- 在ProgressVo中新增desc字段用于存储进度描述
- 在TransferListVo和UrgeListVo中新增attachments字段支持附件上传
- 对UrgeDto中urgeDesc字段添加必填验证注解
- 重构工单分类初始化逻辑，实现内置分类的自动修复和设施设备关联
- 添加内置工单分类编辑限制保护机制
- 实现工单操作权限的动态过滤和适用对象匹配
- 完善工单转办、催办、完成、退单等流程的状态校验和业务逻辑
- 优化工单详情页面的权限计算和进度节点展示
- 更新数据库映射文件以支持新增的附件字段

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->