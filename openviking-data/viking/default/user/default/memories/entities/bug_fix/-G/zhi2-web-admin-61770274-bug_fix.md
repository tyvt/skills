---
decision_id: -G/zhi2-web-admin-61770274-bug_fix
source_repo: 苏住房G/zhi2-web-admin
commit_sha: 61770274a1e0cede79a9f0729e220015a415d8ee
created: 2026-11-03
dedup_key: bug_fix:eb425d6901b58870
memory_type: bug_fix
---

# fix(autonomy): 选项/排序表决撤销按钮权限码修正为 autonomy:decision:repeal



选项表决原用 autonomy:decision:revoke、排序表决原用 autonomy:decisionOptionResponse:revoke，
两个码在菜单权限表中不存在，导致有撤销权限的用户看不到撤销按钮。
后端撤销接口 /autonomy/decision/repeal 要求 autonomy:decision:repeal，统一改正。

禅道 bug: 6077

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->