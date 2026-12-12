---
decision_id: -C--d38f648a-bug_fix
source_repo: 苏住房防汛C端
commit_sha: d38f648a9a3fb851a578ed5f0a54e6ec6c0218bd
created: 2026-11-11
dedup_key: bug_fix:b746290ac8863504
memory_type: bug_fix
---

# fix(flood): 历史记录按 bizState 区分待提交/已提交，修复筛选失效



- inspectionRowToRecord 按后端 bizState 映射 status（0=待提交，1/2=已提交），
  不再写死 submitted，解决待提交工单被归入已提交归档的问题（禅道 #6418）。
- fetchHistoryRemote/countHistory 在远程模式按 status 真实筛选与计数：
  拉全量后按映射后的 status 客户端过滤，保证待提交/已提交归档切换后
  列表与计数准确（已提交含 bizState 1 与 2）。
- 新增 tests/flood-remote.test.ts 覆盖远程模式映射与筛选回归。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->