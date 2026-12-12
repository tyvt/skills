---
decision_id: -V0-be7e1d72-bug_fix
source_repo: 锡山物管V0
commit_sha: be7e1d72a6b2d24a377503c31c1e604a7ca3a31e
created: 2026-01-27
dedup_key: bug_fix:3637d27a50c39783
memory_type: bug_fix
---

# refactor: 统一使用finally处理加载状态



将分散在各处的加载状态设置统一移动到finally块中处理，避免重复代码并确保异常情况下也能正确重置加载状态

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->