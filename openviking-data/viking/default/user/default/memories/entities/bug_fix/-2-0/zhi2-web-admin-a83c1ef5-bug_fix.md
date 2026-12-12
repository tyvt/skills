---
decision_id: -2-0/zhi2-web-admin-a83c1ef5-bug_fix
source_repo: 园区物管2.0/zhi2-web-admin
commit_sha: a83c1ef59bcc8839024a469f4f26f485cb7649e7
created: 2026-08-03
dedup_key: bug_fix:e36d05f477ca8bbd
memory_type: bug_fix
---

# fix(经营用房): 提交行政区划编码改用 regionCode 字段



后端校验依赖 regionCode，避免仅传名称导致「行政区域不能为空」。

Co-authored-by: Cursor <cursoragent@cursor.com>

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->