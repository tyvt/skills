---
decision_id: -V3/zhi2-web-admin-7334d789
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 7334d78994b58109ecfa56db842f8851ccb8b801
created: 2026-11-11
dedup_key: 1b563b94932dfadd
---

# http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=6365 6365 【苏州房地产客测环境】开发企业-企业基本信息-变更，审核流程查看显示空



- 基本信息页「审核流程查看」的 busCode 改为与后端启流程同源：变更单审核中（bizState=1/displayStatus=2）用变更流程码 qybgxq + 变更单 ID；有变更单但未审核中（待提交/驳回）回退原单据 040100 + 备案 ID；菜单码 qyjbxx 只作页面标识，不再用于查流程
- 新增 resolveRecordFlowTarget 工具（src/utils/companyRecordFlowTarget.js）统一 busCode 与 dataId 同源解析，开发/经纪/租赁共用
- 经纪、租赁机构基本信息页补齐审核流程查看：传 bus-code/id/show-audit，经纪变更 jjjgbgxq ↔ 原单据 030110、租赁变更 zljgbgxq ↔ 原单据 030310
- e2e：新增流程查询目标单测（含原单据回退、机构变体），变更全流程用例提交后断言流程抽屉以 qybgxq + 变更单 ID 查询并渲染出流程时间线

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->