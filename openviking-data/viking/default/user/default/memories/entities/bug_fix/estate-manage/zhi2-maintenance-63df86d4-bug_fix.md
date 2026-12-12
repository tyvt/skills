---
decision_id: estate-manage/zhi2-maintenance-63df86d4-bug_fix
source_repo: estate-manage/zhi2-maintenance
commit_sha: 63df86d4c0aebd78d06808f3a484a5bc2142a3aa
created: 2026-05-11
dedup_key: bug_fix:f8896f5ed265581e
memory_type: bug_fix
---

# fix(maintenance): 解决维修申请创建时户室业主账号为空的问题



- 在获取到空的户室业主账号列表时抛出服务异常
- 阻止在缺少必要账号信息的情况下继续创建维修申请流程
- 提供更明确的错误提示信息给用户

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->