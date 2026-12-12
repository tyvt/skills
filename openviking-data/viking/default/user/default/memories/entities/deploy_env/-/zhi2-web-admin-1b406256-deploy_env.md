---
decision_id: -/zhi2-web-admin-1b406256-deploy_env
source_repo: 园区公共收益/zhi2-web-admin
commit_sha: 1b40625669c2adda2dc69250e8489733c1c32b22
created: 2026-11-17
dedup_key: deploy_env:9ebf8423270ca524
memory_type: deploy_env
source_issue: 6676
---

# BUG #6676 【园区物管】业委会账号，满意度调查，问卷发布和满意度结果统计列表还显示其他物业管理区域数据



问卷发布、满意度结果统计两个列表接入导航栏当前所选物业管理区域（业委会登录后弹窗选定）：
B 端请求补 complexId，未选小区时不发列表请求、切换小区后自动重查，避免展示其他物业管理区域数据；
后端同步支持按 complexId 过滤（见后端仓库对应提交）。

http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=6676

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->