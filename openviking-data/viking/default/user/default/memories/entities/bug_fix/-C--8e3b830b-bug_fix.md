---
decision_id: -C--8e3b830b-bug_fix
source_repo: 苏住房防汛C端
commit_sha: 8e3b830bfbae2abb529d4b6ba060058c189e2882
created: 2026-11-03
dedup_key: bug_fix:dde130a96fb69b71
memory_type: bug_fix
---

# feat(flood): 接入真实后端 remote 模式并完成联调 E2E



- 新增 remote 数据模式（VITE_DATA_MODE），对接 service-expand 9610 /v2.0/safety/flood/*
- request.ts 注入 zhi-project-id + Bearer token，解包 JsonResult，双 base（flood/auth）
- aes.ts 纯 JS AES-256-CBC（对齐后端 AESUtil 密码加密）
- store 新增 login/fetchTemplate/searchComplex/submitInspection/submitRescue/
  fetchHistoryPage/countHistory/getRecordAsync，草稿仍本地，demo 行为保留
- 4 个页面模板驱动动态渲染（inspection/detail/history/rescue），物业区域可搜索下拉
- 修复：19 位雪花 ID 经 Number() 精度丢失（改用 String），history->detail 漏传 kind
- 新增真实后端 Playwright E2E（remote.spec.ts，5 场景）+ playwright.config
- .env.example / nginx 同源反代说明（解决 CORS）

验证：typecheck EXIT=0，单测 20/20，build:h5 成功，真实后端 E2E 3 passed

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->