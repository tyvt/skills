---
decision_id: -G/zhi2-web-admin-f2f8fe05-deploy_env
source_repo: 苏住房G/zhi2-web-admin
commit_sha: f2f8fe05ac8d477df72a5189489b4827a5750845
created: 2026-08-03
dedup_key: deploy_env:51dbfba6f47dbc9d
memory_type: deploy_env
---

# fix: 回单凭证下载按部署子路径相对解析资源地址



后端返回 /zhi2-test 路径时，在 /test 等子目录部署下正确拼成 /test/zhi2-test，避免写死域名或部署前缀。

Co-authored-by: Cursor <cursoragent@cursor.com>

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->