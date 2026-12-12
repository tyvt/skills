---
decision_id: -G/zhi2-web-admin-a8fc9c15-bug_fix
source_repo: 苏住房G/zhi2-web-admin
commit_sha: a8fc9c156cbd565f01b0d149c740169e65484fb0
created: 2026-11-03
dedup_key: bug_fix:b750e690294c9de1
memory_type: bug_fix
---

# fix(work-order): 报修工单分类列表诉求对象与详情保持一致



报修分类的诉求对象固定为「物业/物管会/业委会」，编辑弹窗已强制该规则，
但列表沿用历史数据中的 public 值渲染成「公开」，导致列表与详情不一致。

列表 requestObjectsFormatter 增加报修分类短路分支：categoryType === '2'
时直接展示「物业/物管会/业委会」，与 CategoryDialog 保持一致。

禅道 #6071

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->