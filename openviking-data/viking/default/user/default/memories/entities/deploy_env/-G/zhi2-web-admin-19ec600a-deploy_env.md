---
decision_id: -G/zhi2-web-admin-19ec600a-deploy_env
source_repo: 苏住房G/zhi2-web-admin
commit_sha: 19ec600a829ec40e70eb8f70047f855cdba0c277
created: 2026-10-30
dedup_key: deploy_env:31d539a7e1f9181c
memory_type: deploy_env
---

# test(flood): 防汛页面全量补 data-testid 并沉淀注入脚本



为防汛列表/详情/检查页及公共组件(zs-table/zs-search-form/zs-operate-column 等)、登录页注入 data-testid，支撑黑盒 E2E 定位；新增 scripts/inject-testids.cjs、fix-testid-indent.cjs、testid-catalog.json(34 文件 329 条)；更新防汛常见错误台账(E2E 联调与仪表化记录)；同步既有防汛联调脚本与 fixture。不含环境配置 dev-config-*.yml。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->