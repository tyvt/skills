# facility_pages
The facility pages in zhi2-mobile-shimin-h5-b-unlimited are the workbench-adjacent repair and inspection pages plus the issue detail page.

## Routes
- `src/pages.json` placed relevant pages under subpackage root `pages_facility`; confirmed routes include `#/pages_facility/repair/submit` for `我要报修` and `#/pages_facility/record/add` for `添加巡检记录`.

## Page Behavior
- `record/add.vue` uses `currentStep` initialized to 1 and set to 2/1 in handlers; its step 1/2 templates include later step-form labels for `步骤名称`, `标准工时`, `{typeLabel}说明`, and `{typeLabel}图片`.
- `src/pages_facility/issue/detail.vue` `onLoad` sets `detailId` and `source` from options, sets the navigation title to `报事详情` when `options.baoxiu` is absent, calls `initDict()` and `loadData(detailId.value, source.value)`, and listens for `ai-knowledge-quote` with `onAiKnowledgeQuote`.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited",
  "category": "code_module",
  "name": "facility_pages",
  "source_extraction_id": "7f476dadfb494d329dedc6613a546cdb",
  "version": 1,
  "memory_type": "entities"
}
-->