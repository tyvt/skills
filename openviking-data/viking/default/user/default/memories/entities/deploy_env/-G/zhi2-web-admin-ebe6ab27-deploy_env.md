---
decision_id: -G/zhi2-web-admin-ebe6ab27-deploy_env
source_repo: 苏住房G/zhi2-web-admin
commit_sha: ebe6ab27dd38bd3eb9bae99255183b98bae67221
created: 2026-07-31
dedup_key: deploy_env:78b0e8364dc906d5
memory_type: deploy_env
---

# fix(pubRecBankFile): 对账文件下载使用相对路径解析



与图片资源一致，使用 resolveServerAssetUrl 替代 window.origin 拼接，适配子路径部署。

Co-authored-by: Cursor <cursoragent@cursor.com>

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->