---
decision_id: -C/zhi2-mobile-shimin-a84f1412-bug_fix
source_repo: 苏住房C/zhi2-mobile-shimin
commit_sha: a84f1412e89a8c8733b51a8c2054e624a7a689e5
created: 2026-08-21
dedup_key: bug_fix:5f3a7217cda9668e
memory_type: bug_fix
---

# fix: 修复小程序 mp 分支构建并移除苏服办残留引用



移除 App.vue 对已删除 sfb 模块的依赖，补全 usePaging 与 utils 工具导出，
并修正 commonNew 等组件的错误 import 路径。

Co-authored-by: Cursor <cursoragent@cursor.com>

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->