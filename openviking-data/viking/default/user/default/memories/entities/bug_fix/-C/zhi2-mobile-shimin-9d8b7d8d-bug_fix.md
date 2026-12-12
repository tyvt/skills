---
decision_id: -C/zhi2-mobile-shimin-9d8b7d8d-bug_fix
source_repo: 苏住房C/zhi2-mobile-shimin
commit_sha: 9d8b7d8d2534a5aa6e55ea28be73bfbe522d6d55
created: 2026-08-10
dedup_key: bug_fix:f995bb80c2d35163
memory_type: bug_fix
---

# fix(fundPublicity): 修复物业服务企业账户明细无数据时显示NaN



无交易数据时接口可能返回无效日期的占位记录，增加日期校验并过滤无效明细项，确保正确显示空状态。

Co-authored-by: Cursor <cursoragent@cursor.com>

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->