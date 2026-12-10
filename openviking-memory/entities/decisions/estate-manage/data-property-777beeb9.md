---
decision_id: estate-manage/data-property-777beeb9
source_repo: estate-manage/data-property
commit_sha: 777beeb963190e5d9f5c4aff3a557ee3433caa9c
created: 2026-02-10
dedup_key: 1cdafdae17be8581
---

# fix(fundWithdraw): 修复进度款提支用权限验证问题



- 移除注释状态的异常抛出改为实际执行
- 确保进度款只能在竣工验收阶段提支用的业务规则得到强制执行
- 解决因注释掉关键验证逻辑导致的安全隐患


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->