---
decision_id: -/zhi2-web-admin-1f63fc43-bug_fix
source_repo: 园区公共收益/zhi2-web-admin
commit_sha: 1f63fc4366e0363e4ca0593d74806d33960c9c6f
created: 2026-11-17
dedup_key: bug_fix:604d0182ebcd02ec
memory_type: bug_fix
source_issue: 6674
---

# BUG #6674 【园区物管】业委会账号，业主表决短信发送还显示其他物业管理区域的数据



业主表决短信发送列表接入 decisionProjectListMixins（与一般/选项/排序/多议题四类表决列表同一套写法）：
B 端按导航栏当前所选物业管理区域给 /autonomy/decisionSms/page 补 complexId，
未选小区时不发列表请求，切换小区后自动重查，避免搜索条件缓存把请求范围带偏；
后端同步支持按 complexId 过滤（见后端仓库对应提交）。

http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=6674

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->