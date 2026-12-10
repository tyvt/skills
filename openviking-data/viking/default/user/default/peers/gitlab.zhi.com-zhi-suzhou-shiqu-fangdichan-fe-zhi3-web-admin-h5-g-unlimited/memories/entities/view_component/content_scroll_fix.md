
# content-scroll zs-table 修复
content-scroll 表格修复用于防止 zhi2-web-admin 中右侧固定操作列被裁剪。
## 问题
- 在 content-scroll 中，zs-table 将 .el-table 扩展为 max-content，而 .list-card{overflow:hidden} 裁剪了右侧固定的 "operation" 列。
## 修复
- bug-6358 在 index.scss 的 --content-scroll 下添加了 .zs-table-container--content-scroll{overflow-x:auto;overflow-y:hidden} 以支持横向滚动。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "category": "view_component",
  "name": "content_scroll_fix",
  "source_extraction_id": "e89af3197010451c82e4f951e0c5fd15",
  "version": 1,
  "memory_type": "entities"
}
-->