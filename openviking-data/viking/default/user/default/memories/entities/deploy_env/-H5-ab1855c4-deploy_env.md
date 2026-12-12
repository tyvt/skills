---
decision_id: -H5-ab1855c4-deploy_env
source_repo: 无锡锡山业主决策H5
commit_sha: ab1855c45ec7ae4b6155fedf02bb9d0f26860460
created: 2025-12-26
dedup_key: deploy_env:eb50ffc93f6ff62b
memory_type: deploy_env
---

# feat(登录): 添加灵锡登录功能并支持双token机制



- 新增灵锡登录接口和直接添加业主接口
- 实现双token机制，区分V0和V1版本token
- 根据环境变量动态选择登录页面路由
- 更新README文档说明项目架构

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->