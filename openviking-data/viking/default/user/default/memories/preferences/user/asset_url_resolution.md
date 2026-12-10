---
audit_status: valid
last_checked: 2026-11-27T01:16:44+08:00
verdict_note: 命中 resolveServerAssetUrl 与 bulkImportDialog，基于当前页 URL 解析静态资源链接的模式属实。
---

- 当部署在子路径下时，基于当前页面 URL 而非站点根目录来解析 public/server 资源 URL。
- resolveServerAssetUrl.js 使用 `new URL(relative, window.location.href)`，使浏览器保留子路径前缀。
- bulkImportDialog.vue 的错误下载链接也切换为同样的基于当前页面的解析方式。


<!-- MEMORY_FIELDS
{
  "user": "user",
  "topic": "asset_url_resolution",
  "source_extraction_id": "7072da725d544d60a6ec2ce79757e096",
  "version": 1,
  "memory_type": "preferences"
}
-->