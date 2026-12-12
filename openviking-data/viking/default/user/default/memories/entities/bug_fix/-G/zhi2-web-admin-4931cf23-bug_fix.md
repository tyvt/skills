---
decision_id: -G/zhi2-web-admin-4931cf23-bug_fix
source_repo: 榆林G/zhi2-web-admin
commit_sha: 4931cf23ee591a4fa59bd7afd0e889c2e8da17a9
created: 2026-08-05
dedup_key: bug_fix:9fc3c4de9b06c8b6
memory_type: bug_fix
---

# fix(platformConfig): 修复基础配置页详情数据未回填到表单



基础配置为单例接口无需 id，重写 getDetailRequiredParams 避免 getDetail 被跳过，并兼容接口字段命名差异。

Co-authored-by: Cursor <cursoragent@cursor.com>

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->