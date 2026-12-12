---
decision_id: estate-manage/common-framework-c0c1a6f2-bug_fix
source_repo: estate-manage/common-framework
commit_sha: c0c1a6f2e25bfedc285984567b8a318ad1408c17
created: 2026-08-21
dedup_key: bug_fix:d89e1f8630a618bb
memory_type: bug_fix
---

# fix(user): 修复密码更新接口密码解密问题



- 在更新密码接口中对旧密码和新密码进行AES解密
- 保障密码验证逻辑使用解密后的明文密码
- 防止前端加密密码直接存储导致验证失败


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->