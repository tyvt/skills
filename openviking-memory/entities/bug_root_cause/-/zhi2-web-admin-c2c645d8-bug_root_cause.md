---
decision_id: -/zhi2-web-admin-c2c645d8-bug_root_cause
source_repo: 门户/zhi2-web-admin
commit_sha: c2c645d8d26ee719c8db7a6cdd3999b6511a6f8f
created: 2026-11-06
dedup_key: bug_root_cause:47e4bb2dcc4aea79
memory_type: bug_root_cause
changed_files: E2E-EXTERNALINFO.md,e2e/fixtures/portal-auth-helpers.js,e2e/list/externalinfo-crud.spec.js,package.json,playwright.externalinfo.config.js,public/version.json,src/api/portal/user.js,src/components/zs-table/zs-table.vue,src/layout/components/AppMain.vue,src/layout/index.vue,src/router/index.js,src/store/modules/app.js
---

# 合并 origin/develop/v2.6.2-portal：解决 3 处冲突（主题色容错、hexToRgb 容错、首页公告加载）



- app.js：缓存回填保留整段 try/catch 兜底（吸收远端对主题色单独兜底的本意），顺带消除 DEFAULT_REGISTER_URL、PLATFORM_*_FALLBACK_* 的重复声明（两侧都做了上移，直接合并会出现 SyntaxError）
- utils/index.js：hexToRgb 统一返回 null 表示非法色，调用方跳过换肤；不采用远端的 [0,0,0] 退化，否则非法色会把整站刷成黑色
- UnifiedLogin.vue：保留远端 Promise.race 骨架屏超时揭盖 + 本端 noticeList 透传 infoId（公告正文跳转需要）；import 合并为 loading.js(sleep) + openPublicPdf，删掉远端已不再使用的 resolvePublicStaticUrl

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->