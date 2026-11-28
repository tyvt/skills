---
audit_status: valid
last_checked: 2026-11-28T19:48:06+08:00
verdict_note: 苏住房C subdistrict/info/index.vue-33 存在 displayCommunityList，与辖区列表限前5项一致
---
- community/info/index.vue and subdistrict/info/index.vue: unified page and .info-page background to #f7f7f7 (was #eee) with min-height:100vh to fix up-scroll gap
- Jurisdiction lists limited to first 5 items via displayList/displayCommunityList; overflow shows "view all" link redirecting to full list
- Applied across community, subdistrict, house/ProjectDetail, company/info, project/info, project/jurisdiction, subdistrict/jurisdiction pages
- Source session: af66ed37-017b-4e3f-95ee-12512b07c08f; baseline: none

## 验证与归属
- 所属项目：苏住房C
- 验证证据：extracted source=cursor project=苏住房C
- 来源会话：af66ed37-017b-4e3f-95ee-12512b07c08f

<!-- MEMORY_FIELDS
{
  "user": "user",
  "topic": "list_page_styling",
  "source_extraction_id": "3f31c1528f9c4496ab1a514aef213cb4",
  "version": 1,
  "memory_type": "preferences"
}
-->