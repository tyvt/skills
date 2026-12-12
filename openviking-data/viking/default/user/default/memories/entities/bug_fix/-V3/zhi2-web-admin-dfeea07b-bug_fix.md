---
decision_id: -V3/zhi2-web-admin-dfeea07b-bug_fix
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: dfeea07b96468c24ce10e798f8eab0fc6a58d11d
created: 2026-11-13
dedup_key: bug_fix:791f8ff7c4bb8114
memory_type: bug_fix
source_issue: 6563
---

# fix(institution): 经纪机构基本信息变更表单补充机构类型字段



查看态有机构类型但变更编辑态漏字段，导致无法修改。在编辑态 section-form 机构简称后补机构类型 zs-select，绑定 companyType、选项 companyTypeOptions，v-if=!omitCompanyType，disabled=isQxtLocked(companyType)。禅道 bug 6563。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->