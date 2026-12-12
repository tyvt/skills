---
decision_id: -G/zhi2-web-admin-119aed00-bug_fix
source_repo: 惠山二期G/zhi2-web-admin
commit_sha: 119aed00a28314a0881b628f66e8ecec31d4302f
created: 2026-11-06
dedup_key: bug_fix:b099c8fc40b6e628
memory_type: bug_fix
source_issue: 6124
---

# BUG #6124 【惠山物管】从待办任务中跳转到停车泊位详情没有审核按钮



待办跳转解析业务主键时补充 detailId 兜底，避免待办无 path 时详情页拿不到 id
http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=6124

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->