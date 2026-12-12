---
decision_id: -H5-acbf0aca-bug_fix
source_repo: 太仓一网通办H5
commit_sha: acbf0aca38c728ac38453113b26bce33f2be92a4
created: 2026-08-06
dedup_key: bug_fix:b9fa55b8c2c6034d
memory_type: bug_fix
---

# fix: 一般表决人脸识别后提交完整表决范围



改用 submitVote 获取并提交全部 decisionRangeIds，避免 decisionRangeId 缺失导致接口报错；调整人脸识别成功后的跳转与成功页展示逻辑。

Co-authored-by: Cursor <cursoragent@cursor.com>

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->