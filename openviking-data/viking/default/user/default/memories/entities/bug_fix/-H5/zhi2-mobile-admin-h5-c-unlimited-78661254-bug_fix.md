---
decision_id: -H5/zhi2-mobile-admin-h5-c-unlimited-78661254-bug_fix
source_repo: 无锡市区小程序嵌入H5/zhi2-mobile-admin-h5-c-unlimited
commit_sha: 786612549d87a0ff773a7f5154403d91a91b2bb0
created: 2026-07-31
dedup_key: bug_fix:be8b2878ea422c69
memory_type: bug_fix
---

# 修复维修资金交易详情项目信息不显示的问题。



当接口同时返回空的 proDeal 与有效的 ProDeal 时，依次尝试各字段名并取首个有效数据，同时统一交易字段命名。

Co-authored-by: Cursor <cursoragent@cursor.com>

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->