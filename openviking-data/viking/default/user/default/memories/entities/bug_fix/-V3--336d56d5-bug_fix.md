---
decision_id: -V3--336d56d5-bug_fix
source_repo: 苏州市房地产检测V3后端仓库
commit_sha: 336d56d55705b141dd7fce5ca3b20c0ecad85ffb
created: 2026-11-19
dedup_key: bug_fix:65035b291e3c4799
memory_type: bug_fix
---

# fix(agency-personnel): 凭证接口补齐证书类型与编号字段 #6455



电子信息卡专业资格/资格证书原读取 credential.certificateType/certificateCode，
但凭证 VO 未返回这两字段导致显示空。现从最高等级有效证书回填
certificateType/certificateCode，前端读取保持不变。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->