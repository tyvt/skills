---
decision_id: -V3/zhi2-web-admin-8b116ae8
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 8b116ae8c510e556c17ee44269dfcefc091a1ad3
created: 2026-11-03
dedup_key: eb124d7502096482
---

# fix(institutionRegister): 单页注册要件上传按配置 fileType 放行（委托授权书架支持 word）



委托授权书配置 fileType=1,0,3（word/pdf/img），页面提示已显示 .doc,.docx,.png,.jpg,.pdf，
但单页表单上传前校验走 validateAppendixFile 的硬编码 .png/.jpg/.pdf，导致上传 word 被前端拦截。
改为按要件 fileType 命中 file_type 字典 remark 推导允许扩展名（与 Step3Appendix/InstitutionUploadItem 口径一致），
未命中时回落到默认清单。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->