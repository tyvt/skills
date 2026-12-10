---
audit_status: valid
last_checked: 2026-11-28T03:17:18+08:00
verdict_note: 园区物管2.0 ImageGrid.vue 与 checkRequiredAppendix 命中，代码一致
---

- 倾向于让 ImageGrid.vue 使用 dictValue==='0' 来检测图片类型并修正索引，避免出现导致预览失败的 undefined elem.remark 访问。
- 倾向于让 AgencyBranchDetail 的 save 通过新增的 utils/appendix.js checkRequiredAppendix 在 handleSave 中校验必填附件，并在取消或退出登录前也校验。
- 倾向于扩展 FileList.vue 以支持更多文件格式。


<!-- MEMORY_FIELDS
{
  "user": "user",
  "topic": "image_preview_validation",
  "source_extraction_id": "90cef1a211a94d8cae6604bafd443cb9",
  "version": 1,
  "memory_type": "preferences"
}
-->