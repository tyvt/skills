---
decision_id: -/zhi2-property-7d5ecf31
source_repo: 苏住房后端/zhi2-property
commit_sha: 7d5ecf31e4c343a5725bbe8ef74b2f391b5ef081
created: 2026-10-22
dedup_key: c968faa96144c065
---

# bug 5494 【苏住房客测/生产环境】公共查询-物业管理信息月报表与物业管理信息月报表统计隐藏本年新增



http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=5494

本次将「本年新增」列相关代码改为注释保留式临时处理，逻辑行为不变，
统一标记 "===== bug#5494：「本年新增」列临时隐藏，恢复时去掉注释即可 ====="，
后续需要恢复时按标记取消注释即可。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->