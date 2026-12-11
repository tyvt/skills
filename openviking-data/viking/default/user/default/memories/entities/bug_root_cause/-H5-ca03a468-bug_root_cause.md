---
decision_id: -H5-ca03a468-bug_root_cause
source_repo: 惠山二期H5
commit_sha: ca03a46888c02c2192559c2289df2cb0f182e3f7
created: 2026-10-10
dedup_key: bug_root_cause:026324cb540f66f1
memory_type: bug_root_cause
changed_files: zhi2-mobile-admin-h5-c-unlimited
---

# revert: 回退 H5 PDF 应用内预览相关改动



根因已确认为 nginx 外网代理配置，恢复原有 filePreview 行为。

Co-authored-by: Cursor <cursoragent@cursor.com>

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->