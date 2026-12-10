---
decision_id: -V3/zhi2-web-admin-e5904fe3
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: e5904fe33a1f5db709cd35cbc8f7ee9cac0f71b8
created: 2026-11-05
dedup_key: b69a06389d9e2c7c
---

# fix(bug6209): 账户开户提交直接调用 openAccountSubmit，不再走审批流避免已办仍滞留待办



账户开户(ACCOUNT_OPEN)的提交按钮沿用了通用 ZsSubmit，会走审批流配置(070401)创建流程实例并生成「审批」待办任务；但开户单据实际通过备案(openAccountRecord)完结，该流程任务不会被处理完成，导致审核完成的单据仍显示在待办里。

改为对齐 V1：ACCOUNT_OPEN 隐藏通用流程提交，新增提交按钮直接调用 /prefund/regulatoryAccount/openAccountSubmit，仅将单据置为已提交(READ_COMMITTED)，不创建流程实例。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->