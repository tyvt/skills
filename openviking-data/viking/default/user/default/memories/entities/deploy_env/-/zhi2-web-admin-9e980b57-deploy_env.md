---
decision_id: -/zhi2-web-admin-9e980b57-deploy_env
source_repo: 门户/zhi2-web-admin
commit_sha: 9e980b57beb1e4e39475f94c434e58369e79e3be
created: 2026-11-04
dedup_key: deploy_env:4bf5850ef3374546
memory_type: deploy_env
---

# test(externalInfo): 补充对外信息配置 E2E 用例并本地联调走通



- e2e/list/externalinfo-crud.spec.js：列表/新增/查询/查看详情/编辑/发布/删除/置顶取消置顶 8 个用例
- e2e/fixtures/portal-auth-helpers.js：门户账号密码登录 + 动态路由跳转辅助
- playwright.externalinfo.config.js：指向本地 nginx 站点(8093)的 E2E 配置（不启动 dev server）
- package.json：新增 test:e2e:externalinfo 脚本
- E2E-EXTERNALINFO.md：本地后端启动/构建部署/跑测说明

任务 1497 全部用例浏览器内跑通（8/8）

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->