---
audit_status: valid
last_checked: 2026-11-28T11:32:12+08:00
verdict_note: 苏州V3 AgencyPersonnelDetail 存在、accept-types 存在，agencyPersonnel 目录下误传的 file-type 0命中，符合"移除错误传参"修复
---
# ImageUpload误传数组file-type致报错
苏州市房地产监测V3 的 AgencyPersonnelDetail 向 ImageUpload 误传数组 file-type，导致 allowedTypes 为 undefined 并调用 .join('/') 报错，移除传参修复。

## 问题根因
- `ImageUpload/index.vue` 的 `file-type` 仅接受字符串映射内置类型列表
- `AgencyPersonnelDetail.vue` 误传数组导致 `allowedTypes` 计算为 undefined 并调用 `.join('/')` 报错

## 修复方案
- 移除错误 `file-type` 传参（默认 image 涵盖 png/jpg/jpeg）
- 自定义后缀应改用 `accept-types` 属性

## 验证与归属
- 验证证据：extracted source=cursor project=苏州市房地产监测V3
- 验证证据：src=苏州市房地产监测V3/330.md
- 涉及文件：d:/repository/苏州市房地产监测V3/zhi2-web-admin/src/components/ImageUpload/index.vue、d:/repository/苏州市房地产监测V3/zhi2-web-admin/src/views/institution/agencyPersonnel/components/AgencyPersonnelDetail.vue
- 所属项目：苏州市房地产监测V3；来源会话：9449756e-c27f-4b6f-8d25-58ca3b632943；代码基线：none

<!-- MEMORY_FIELDS
{
  "category": "苏州市房地产监测V3技术",
  "name": "imageupload_filetype_bug",
  "source_extraction_id": "8eb23ada33d04411a8df7adbe568f048",
  "version": 2,
  "memory_type": "entities"
}
-->