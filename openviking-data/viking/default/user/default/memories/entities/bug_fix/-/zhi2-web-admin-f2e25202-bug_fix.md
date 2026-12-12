---
decision_id: -/zhi2-web-admin-f2e25202-bug_fix
source_repo: 园区公共收益/zhi2-web-admin
commit_sha: f2e25202704197164f25fc696ac112f96bcc2e3a
created: 2026-11-17
dedup_key: bug_fix:b78fa1ddc5f76586
memory_type: bug_fix
source_issue: 6680,6681
---

# BUG #6681 【园区物管】业委会账号，物业承接查验备案选择物业管理区域还能选到别的物业管理区域



物业承接查验备案新增/编辑选择物业管理区域：B端（业委会/业主等）此前调用 /property/complex/pageNoScope 时未携带当前所选小区id，未按小区过滤，导致可选到其他物业管理区域。
现参考招标备案（BUG #6680）/业主自治表决同一写法：B端按导航栏当前项目 complexId 精确筛选，未选小区时提示并中止；非B端保持原逻辑不受影响。后端 pageNoScope 已支持 complexId 过滤，无需改动后端。

http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=6681

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->