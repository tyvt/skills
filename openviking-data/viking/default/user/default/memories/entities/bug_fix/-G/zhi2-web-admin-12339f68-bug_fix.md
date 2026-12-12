---
decision_id: -G/zhi2-web-admin-12339f68-bug_fix
source_repo: 惠山二期G/zhi2-web-admin
commit_sha: 12339f687d98375d6d0c0ea094247cb402a84701
created: 2025-12-01
dedup_key: bug_fix:d9699961617d4329
memory_type: bug_fix
---

# fix(utils): 修复图片路径前缀处理逻辑



确保仅处理相对路径且未添加过前缀的图片
排除已包含协议头的绝对路径

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->