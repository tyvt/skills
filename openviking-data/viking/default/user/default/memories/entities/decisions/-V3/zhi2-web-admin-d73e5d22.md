---
decision_id: -V3/zhi2-web-admin-d73e5d22
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: d73e5d22826a91c392ea81cc4fb2318a7062a25e
created: 2026-11-03
dedup_key: 3d715f11e2dd154a
---

# fix(prefund): 修正新页面下拉选项渲染并补充 E2E UI 实测用例(#1413 #1415)



- zs-select 只接受 :options（dictLabel/dictValue），详情页 4 处 zs-option 子节点改为 :options
- regulatorOrg 详情页补 DETAIL_COL_FULL import，修复 view 态 ReferenceError 导致整页空白
- superviseAgreementNew 协议版本改为 computed 映射 regulatoryAgreementVId
- 新增 3 个 E2E spec：菜单/列表渲染、新增-保存-详情回显全链路

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->