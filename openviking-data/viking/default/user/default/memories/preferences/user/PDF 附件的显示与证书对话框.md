---
audit_status: valid
last_checked: 2026-11-29T18:44:17+08:00
verdict_note: detailAttachmentDisplay.js 存在，-9 定义 /assets/images/file/1.png，PDF 缩略图约定属实。
---
- 优先使用 `detailAttachmentDisplay.js` 处理原始图像和带有固定图片 `/assets/images/file/1.png` 的 PDF。
- 在 `detail-template.vue` 中，PDF 以 100×100 缩略图显示，并在新窗口打开。
- 证书对话框不固定为 `92vh`，随内容增长，超出时设置 `max-height` 并出现滚动条。

<!-- MEMORY_FIELDS
{
  "user": "user",
  "topic": "主题标题: PDF 附件的显示与证书对话框",
  "source_extraction_id": "714112251c1e4d518ef39926220c4c7e",
  "version": 1,
  "memory_type": "preferences"
}
-->


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->