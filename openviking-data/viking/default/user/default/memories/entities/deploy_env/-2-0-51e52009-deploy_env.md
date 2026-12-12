---
decision_id: -2-0-51e52009-deploy_env
source_repo: 园区物管2.0
commit_sha: 51e5200917c04d8bd6a32532c5cf22a681d52c15
created: 2025-11-26
dedup_key: deploy_env:34b5c993e9b961bd
memory_type: deploy_env
---

# fix(登录): 加密登录密码并更新环境变量配置



在登录页面添加CryptoJS库对密码进行AES加密，提高安全性
更新测试、开发和生成环境的基础API路径配置

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->