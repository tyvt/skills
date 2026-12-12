---
decision_id: -V3--fe00b945-deploy_env
source_repo: 苏州市房地产检测V3后端仓库
commit_sha: fe00b9459c9e102b48405bc2df1076732c89dea5
created: 2026-12-04
dedup_key: deploy_env:85cc125ba667fe7b
memory_type: deploy_env
---

# http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=7230 7230 【苏州房产客测环境】专业资格证书管理，维护的备注不显示: 备注链路后端全缺失补齐——T_PERSONNEL_CERTIFICATE新REMARK VARCHAR2(300)列(changelog V3.0.0-20261204-001), 实体/DTO/VO三处补remark字段, DTO带@Size(max=300)校验对齐前端maxlength, add/edit/import走BeanUtil.copyProperties自动生效, VO不加@Excel导出列不变; 导入模板口径维持不含备注(用户确认)

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->