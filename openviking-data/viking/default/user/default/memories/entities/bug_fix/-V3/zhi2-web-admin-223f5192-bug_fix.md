---
decision_id: -V3/zhi2-web-admin-223f5192-bug_fix
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 223f5192452a07bec62fbfa5e79b8b1ba7e40aec
created: 2026-11-03
dedup_key: bug_fix:dadb7cf33b61a666
memory_type: bug_fix
source_issue: 6057
---

# fix(priceFiling): 楼幢维护详情补充「楼幢类型」字段(bug #6057)



价格备案按楼幢类型统计，但楼幢维护页缺失楼幢类型维护，导致楼幢备案均价/本次批次备案均价暂无数据。
- 基本信息编辑态新增楼幢类型下拉(prop buildingType, 复用 buildTypeOptions)
- 查看态 DetailTemplate 新增楼幢类型 tag 展示
- 补充 buildingType 必填校验
- 字典由 BUILDING_TYPE(仅3项,不完整) 修正为 building_type(完整 1低层/2多层/3小高层/4高层/5超高层/22多联别墅)，与楼幢表 BUILDING_TYPE 实际取值一致

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->