---
decision_id: -/zhi2-web-admin-92153616
source_repo: 园区公共收益/zhi2-web-admin
commit_sha: 921536160c72cdb3925faf5490c3926d5cd1716b
created: 2026-11-19
dedup_key: 0d2a1be60e74c4c7
---

# BUG #6785 【园区物管】表决结果公示后会回显到维修申请详情，那预算和决算详情也需要



预算/决算详情页「项目公示」区口径对齐维修申请详情（BUG #6400）：
在「当前节点公示（预算 1 / 决算 3，挂维修项目）」基础上，一并展示本项目表决单产生的
「表决结果公示（16，挂表决）」。

- budget/final 的 publicityTable 改传 relationProjectId / relationProjectPublicityType /
  relationDecisionRelBusinessType / relationApplyCodes，不再按 relBusinessId+publicityType 精确过滤，
  因为「当前节点公示」与「表决结果公示」主键不同源
- relationApplyCodes 由项目下维修申请编号（| 拼接）生成 (^|,)(a|b)(,|$) 正则，避免编号前缀误命中
- 列表页把 form.relBusinessCodes 传给公示组件（预算/决算详情、申报详情、申报审核详情、综合查询）

表决列表口径不变：预算看概算+预算，决算看概算+预算+决算。

http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=6785

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->