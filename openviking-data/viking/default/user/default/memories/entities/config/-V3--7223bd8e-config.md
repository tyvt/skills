---
decision_id: -V3--7223bd8e-config
source_repo: 苏州市房地产检测V3后端仓库
commit_sha: 7223bd8e7ab0e989a9ca3db2beb73c1fbbe376f5
created: 2026-11-11
dedup_key: config:84a44bd948ad9b6d
memory_type: config
---

# http://zentao-biz.zhi.com/index.php?m=task&f=view&taskID=2408 2408 【房产】开发企业管理 - 企业基本信息变更支持 办公信息变更



- 终审 finish() 不再把变更单的联系人/联系电话覆盖到管理员角色账号（T_OPERATOR）的姓名/电话：管理员信息由「管理员维护」独占维护，用联系人覆盖会把管理员资料改错。办公信息自本单起可在变更单中维护，但不联动管理员账号
- 连带删除仅服务于该覆盖逻辑的 getAdminOperators()，以及随之不再使用的 operatorService / remoteUserService 注入和相关 import
- 法定代表人变更联动管理员仍走 companyAdminService.syncLegalPersonChange（CompanyAdmin 维度），不受影响

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->