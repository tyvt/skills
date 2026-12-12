---
decision_id: -/zhi2-web-admin-31b1dfe6-bug_fix
source_repo: 园区公共收益/zhi2-web-admin
commit_sha: 31b1dfe6e03e04d9cf4c7f586867273b0691f47a
created: 2026-11-17
dedup_key: bug_fix:d1949936e090b72a
memory_type: bug_fix
source_issue: 6680
---

# BUG #6680 【园区物管】业委会账号，招标备案新增，选择物业管理区域还能选到别的物业管理区域



招标备案新增/编辑选择物业管理区域：B端（业委会/业主等）此前未携带当前所选小区id，
调用 /property/complex/pageNoScope 时未按小区过滤，导致可选到其他物业管理区域。
现参考业主自治表决选择弹窗（getDecisionComplexFilter）同一写法：B端按导航栏当前项目
complexId 精确筛选，未选小区时提示并中止；非B端保持原逻辑不受影响。后端 pageNoScope
已支持 complexId 过滤，无需改动后端。

http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=6680

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->