---
decision_id: -V3--c57b437e-bug_root_cause
source_repo: 苏州市房地产检测V3后端仓库
commit_sha: c57b437e0b349e9a85bb993ea3a4fff5f6d788e7
created: 2026-11-02
dedup_key: bug_root_cause:f892066fe30344dc
memory_type: bug_root_cause
changed_files: .../service/impl/CompanyRecordServiceImpl.java,.../service/impl/CompanyRegisterServiceImpl.java
---

# http://zentao-biz.zhi.com/index.php?m=task&f=view&taskID=2234 2234 【房产】开发企业管理员逻辑改动



修复：入网认证提交误报"部门信息中已存在此机构名称"
根因：首次注册在 saveData 远程建部门后被新增的"受托人手机号校验"拦截，本地事务回滚但远程部门不回滚，残留孤儿部门；入网提交按父部门+名称查重只返回一条，命中的是孤儿部门而非本企业部门，误判名称被占用
1.受托人手机号校验前置到 saveData 入口（任何落库/远程调用之前），杜绝孤儿部门再产生
2.入网提交查重：同名部门非本企业时，进一步校验其是否归属另一家在用企业；孤儿部门放行

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->