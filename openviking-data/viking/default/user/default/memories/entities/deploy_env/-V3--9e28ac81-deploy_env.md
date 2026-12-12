---
decision_id: -V3--9e28ac81-deploy_env
source_repo: 苏州市房地产检测V3后端仓库
commit_sha: 9e28ac812c3b230a0727a48ece6a625eb797d09f
created: 2026-12-07
dedup_key: deploy_env:1e5394c3f3fc4a02
memory_type: deploy_env
---

# http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=7281 7281 【苏州房产客测环境】经纪机构注册-工商提取后自动带出的数据不允许编辑但刷新后又都允许编辑了-后端详情透出企信通提取快照：CompanyRegisterDto 新增 qxtSnapshot(QxtEntInfoVo 原样 JSON)与 qxtExtractTime 两字段——companyRegister2Dto 与 InstitutionRegisterServiceImpl.query 均为 BeanUtil.copyProperties(entity,Dto) 自动拷贝，/company/companyRegister/detail 与 /company/institutionRegister/step/query 两接口同时生效，供前端按提取时同口径(collectQxtLockedFields)重建工商提取锁定字段清单，修复刷新后锁定态丢失；存量无快照单据该字段为 null，前端按可编辑兜底，行为不变

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->