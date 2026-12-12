---
decision_id: estate-manage/zhi2-property-efb57613-bug_fix
source_repo: estate-manage/zhi2-property
commit_sha: efb57613b91ac2a75c0029a9fc95bd48cad4f41c
created: 2026-07-06
dedup_key: bug_fix:f88bce7d48a84ee9
memory_type: bug_fix
---

# fix(workOrder): 修复工单受理权限校验逻辑



- 在computeCanAccept方法调用中添加orderType参数
- 更新canAccept方法签名以包含orderType参数
- 实现报修工单仅允许物业企业受理的业务规则
- 修改核心受理判断逻辑文档注释
- 重构权限校验流程以支持不同类型工单的差异化处理

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->