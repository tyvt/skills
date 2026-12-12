---
decision_id: estate-manage/zhi2-property-2a0a2990-bug_fix
source_repo: estate-manage/zhi2-property
commit_sha: 2a0a29906a91e24fe67c19bc8577bbdf78a5adf6
created: 2026-01-06
dedup_key: bug_fix:12a024891b6c42fc
memory_type: bug_fix
source_issue: 34532
---

# http://zentao.zhi.com/task-view-34532.html req 5334 task 34532【后端】【锡山共有资金】锡山移动端做法



fix(ctUserIdentity): 修复用户身份信息保存逻辑

- 将 save 方法替换为 saveOrUpdate 方法以支持更新操作
- 确保用户身份信息能够正确更新而不是重复保存

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->