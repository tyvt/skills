# content-scroll zs-table Fix
The content-scroll table fix prevents the right fixed operation column from being clipped in zhi2-web-admin.
## Problem
- In content-scroll, zs-table expanded .el-table with max-content while .list-card{overflow:hidden} clipped the right fixed "operation" column.
## Fix
- bug-6358 added .zs-table-container--content-scroll{overflow-x:auto;overflow-y:hidden} under index.scss --content-scroll for horizontal scrolling.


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