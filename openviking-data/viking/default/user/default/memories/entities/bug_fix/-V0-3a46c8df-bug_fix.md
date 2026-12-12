---
decision_id: -V0-3a46c8df-bug_fix
source_repo: 园区V0
commit_sha: 3a46c8dfb44c6f1cfc2594b082b1d44ff4b9b474
created: 2025-12-03
dedup_key: bug_fix:507d377c23ccd5d4
memory_type: bug_fix
---

# fix: 移除created中多余的getuniteCodeList调用并添加调试日志



移除created生命周期钩子中多余的getuniteCodeList方法调用，避免重复请求。
同时在获取楼层信息时添加console.log调试信息以便排查问题

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->