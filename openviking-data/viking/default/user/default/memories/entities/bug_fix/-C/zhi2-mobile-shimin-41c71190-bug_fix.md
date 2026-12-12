---
decision_id: -C/zhi2-mobile-shimin-41c71190-bug_fix
source_repo: 苏住房C/zhi2-mobile-shimin
commit_sha: 41c71190d6a1b53e3d6ea42a7d180436c805f881
created: 2026-08-14
dedup_key: bug_fix:8d06b01202055e4a
memory_type: bug_fix
---

# fix(sign): 修复 H5 签字上传未传 file 字段导致后端报错



httpInstance 在无 filePath 时将 File 对象转为 files 数组上传，并补充 SignBoard 上传异常处理。

Co-authored-by: Cursor <cursoragent@cursor.com>

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->