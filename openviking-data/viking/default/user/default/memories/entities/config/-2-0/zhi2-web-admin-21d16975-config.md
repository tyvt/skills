---
decision_id: -2-0/zhi2-web-admin-21d16975-config
source_repo: 园区物管2.0/zhi2-web-admin
commit_sha: 21d1697533875cd28a0cb114de69a64609086ca5
created: 2026-10-20
dedup_key: config:b9a4c01a2773b38d
memory_type: config
---

# feat: 默认密码生成规则调整为 Aa+手机号后6位+!



- 新增 utils/initialPassword.js 统一生成默认密码
- 系统管理-用户管理：新增用户、编辑-初始化密码
- 从业主体-操作人员：新增企业用户、编辑-重置密码
- 业主自治-组织用户授权：新增、编辑-初始化密码
- 移除后端初始密码配置接口(/system/config/getInitialPassword)依赖

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->