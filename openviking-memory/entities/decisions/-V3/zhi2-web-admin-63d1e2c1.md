---
decision_id: -V3/zhi2-web-admin-63d1e2c1
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 63d1e2c1ad4447dc9afd916f83676160c7cefe21
created: 2026-11-11
dedup_key: d0c3fcc6350abff4
---

# fix(agency-personnel): 电子信息卡专业资格/资格证书读取正确字段



专业资格由 credential.professionName(后端无此列) 改为读取 credential.certificateType
并走 company_personnel_certificate_type 字典转义；资格证书由 professionCode 改为
certificateCode。修复电子信息卡专业资格显示空的问题。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->