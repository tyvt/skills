---
decision_id: -/zhi2-web-admin-fbbbd9f0-bug_fix
source_repo: 园区公共收益/zhi2-web-admin
commit_sha: fbbbd9f0b4c05d06dcfe57f8e99b2d3d1cb158bc
created: 2026-11-17
dedup_key: bug_fix:6a7515bea4ad73f5
memory_type: bug_fix
source_issue: 6674
---

# BUG #6674 【园区物管】业委会账号，业主表决短信发送还显示其他物业管理区域的数据 —— 弹窗同样按当前小区过滤



接上一提交，把「新增」流程里的两个弹窗也补齐小区范围（B 端取导航栏当前所选物业管理区域）：
- 「选择表决数据」弹窗（/autonomy/decisionSms/decisionPage）：filter-params 补 complexId，避免选到别的小区的已备案表决
- 「表决范围户室」弹窗（/autonomy/decisionSms/rangeHousePage）：请求参数补 complexId
未选小区（或 G 端）时不传，保持原口径不过滤；后端已同步支持按 complexId 过滤。

http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=6674

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->