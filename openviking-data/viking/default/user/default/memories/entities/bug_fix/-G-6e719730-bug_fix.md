---
decision_id: -G-6e719730-bug_fix
source_repo: 昆山G
commit_sha: 6e719730dba44bdc38a721d0531fc85a095894bf
created: 2026-09-24
dedup_key: bug_fix:5a07d5e26ced23e8
memory_type: bug_fix
---

# fix: 物业费申报导入错误文件使用 /statics 路径直连下载



避免将静态资源路径与 VUE_APP_BASE_API 拼接导致 Nginx /statics 代理失效。

Co-authored-by: Cursor <cursoragent@cursor.com>

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->