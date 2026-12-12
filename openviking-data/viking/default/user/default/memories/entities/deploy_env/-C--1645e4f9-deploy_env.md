---
decision_id: -C--1645e4f9-deploy_env
source_repo: 苏住房防汛C端
commit_sha: 1645e4f922a51e160f3107830d8dbff90637204e
created: 2026-11-03
dedup_key: deploy_env:3f93ede4156fd2ee
memory_type: deploy_env
---

# fix: test 环境 API 基址与登录图形验证码



- 新增 .env.test（remote + /api-flood、/api-auth）供 CI test 构建
- 登录页加载 GET /v2.0/code，提交 code+uuid 与网关校验对齐
- isConfigured 识别 VITE_AUTH_BASE_URL；补充联调文档

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->