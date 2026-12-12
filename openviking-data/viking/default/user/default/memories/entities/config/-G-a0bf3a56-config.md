---
decision_id: -G-a0bf3a56-config
source_repo: 苏住房G
commit_sha: a0bf3a56f0c49de7c3062681818e467aa45174ef
created: 2026-10-30
dedup_key: config:617b635b5e07bf52
memory_type: config
---

# test(e2e): 新增独立防汛 E2E 测试包 e2e-flood 并更新子模块 testid 提交



仓库根新增 e2e-flood/ 独立黑盒 Playwright 测试包(自带 package.json/lib/cases/run-all，零前端源码依赖，通过 DOM+data-testid 驱动运行应用)；子模块 zhi2-web-admin 更新至 19ec600a8(防汛页面全量 data-testid)。不含 env/.env、worktrees、调试脚本等无关改动。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->