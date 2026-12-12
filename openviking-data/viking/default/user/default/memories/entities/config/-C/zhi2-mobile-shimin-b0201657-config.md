---
decision_id: -C/zhi2-mobile-shimin-b0201657-config
source_repo: 苏住房C/zhi2-mobile-shimin
commit_sha: b0201657bdfb89f6ca3b81be7126e9fd6e31cdf4
created: 2026-08-14
dedup_key: config:331e2a242a39cabf
memory_type: config
---

# refactor: 移除非 sfb 分支的苏服办网关逻辑，恢复 API 直连



删除苏服办网关封装与登录流程，业务请求改回 uni.request 直连 /api/v2.0 和 /szf，登录入口恢复为普通登录页。

Co-authored-by: Cursor <cursoragent@cursor.com>

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->