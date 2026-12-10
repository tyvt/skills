---
decision_id: -/zhi2-web-admin-139beac6
source_repo: 门户/zhi2-web-admin
commit_sha: 139beac67e49a0ca057b526d37ee8644c616d806
created: 2026-10-29
dedup_key: bc2380ce18897cbd
---

# fix(login): 登录成功后支持回跳 redirect 目标页



登录页此前忽略 ?redirect= 参数，登录成功永远回首页；
携带 redirect 进入时改为回目标页，无 redirect 行为不变。


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->