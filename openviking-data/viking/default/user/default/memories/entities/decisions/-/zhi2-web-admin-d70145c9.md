---
decision_id: -/zhi2-web-admin-d70145c9
source_repo: 园区公共收益/zhi2-web-admin
commit_sha: d70145c951c40ee14f32ef869ada5132888927dc
created: 2026-11-16
dedup_key: 06030dd3ddd924cc
---

# bugfix: 6443 【园区物管】维修改造方案详情，项目表决那的业务状态显示的是数字



表决单的 bizState 是流程业务状态（0 待提交 / 1 审核中 / 2 已备案），对应全局 biz_state 字典；原列误配了 MF_CURRENT_STATE（维修项目当前节点 00~10），码值对不上，页面直接显示数字。改为 biz_state 字典。

http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=6443

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->