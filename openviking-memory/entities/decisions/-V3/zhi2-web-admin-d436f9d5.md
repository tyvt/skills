---
decision_id: -V3/zhi2-web-admin-d436f9d5
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: d436f9d5845865a67cef3a155d388bbcd793502e
created: 2026-10-30
dedup_key: 5aad7bbe5907ab05
---

# fix(lease-open): 开业信息确认页与报送页区块对齐，补办公信息与租赁经营情况



审核端（开业信息确认）原先复用入网备案区块，首块标题写成「基本信息」，且缺办公信息、租赁经营情况两节。改为租赁机构直接复用报送页同一组件 LeaseEntryNetworkSections（is-view），区块与字段以报送为准：营业执照信息/办公信息/法定代表人信息/机构管理员信息/租赁经营情况/附件上传。

非租赁（经纪、开发企业）仍走原 AgencyEntryNetworkSections 分支，机构状态调整与审批按钮行为不变。

新增 e2e/company/lease-opening-audit-parity.spec.js 回归：断言确认页区块标题顺序、办公信息与租赁经营情况字段及字典翻译，并直接对比两端区块标题一致。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->