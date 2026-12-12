---
decision_id: -G/zhi2-web-admin-3bce7aae-bug_fix
source_repo: 榆林G/zhi2-web-admin
commit_sha: 3bce7aae813a9485803dde87275339b7f1b6aac0
created: 2026-07-27
dedup_key: bug_fix:9ecc22c2b65feee0
memory_type: bug_fix
---

# fix: 修复选项表决详情查看表决项其他材料附件显示异常



查看模式下 ownerFileList 为对象数组，不应 join 为字符串导致显示 [object Object]。

Co-authored-by: Cursor <cursoragent@cursor.com>

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->