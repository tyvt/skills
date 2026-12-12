---
decision_id: -2-0/zhi2-web-admin-6b437ff9-config
source_repo: 产品2.0/zhi2-web-admin
commit_sha: 6b437ff9eac78033b6e6572d3b7c2a3ebd545bcd
created: 2026-09-24
dedup_key: config:473b421b77e84f83
memory_type: config
---

# chore: 构建后校验腾讯地图 Key 未打入静态资源



增加 verify:map-key 脚本并在 production build 后自动执行，避免 qq.map.key 配置化后仍将明文 Key 打进 bundle。

Co-authored-by: Cursor <cursoragent@cursor.com>

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->