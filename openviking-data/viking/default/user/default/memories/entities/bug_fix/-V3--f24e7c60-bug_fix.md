---
decision_id: -V3--f24e7c60-bug_fix
source_repo: 苏州市房地产检测V3后端仓库
commit_sha: f24e7c600b4a9fff8d190e7a1d0517cc35fa7c79
created: 2026-12-02
dedup_key: bug_fix:3e6587cab5477404
memory_type: bug_fix
---

# fix 监管账户/缴款通知 keyWord 多列拼接LIKE在生产DM查不出数据



DM非Oracle兼容模式下 NULL||'x'=NULL，拼接列任一为空整串即NULL，
导致关键词过滤恒不命中；拆为每列独立OR LIKE。另修正account_type
等值过滤与NVL(account_type,'1')='1'兜底互相矛盾的问题。

Generated with [Devin](https://devin.ai)

Co-Authored-By: Devin <158243242+devin-ai-integration[bot]@users.noreply.github.com>

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->