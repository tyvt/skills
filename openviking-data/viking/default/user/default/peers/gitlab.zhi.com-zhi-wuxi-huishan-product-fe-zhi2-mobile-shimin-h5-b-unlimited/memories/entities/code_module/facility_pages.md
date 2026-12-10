# facility pages（实体记录）


# facility_pages
zhi2-mobile-shimin-h5-b-unlimited 中的设施页面是工作台相邻的报修与巡检页面，加上问题详情页面。

## 路由
- `src/pages.json` 把相关页面放在分包根 `pages_facility` 下；已确认路由包括 `我要报修` 对应的 `#/pages_facility/repair/submit` 和 `添加巡检记录` 对应的 `#/pages_facility/record/add`。

## 页面行为
- `record/add.vue` 使用 `currentStep` 初始化为 1，并在处理函数中设为 2/1；其步骤 1/2 模板包含后续步骤表单标签 `步骤名称`、`标准工时`、`{typeLabel}说明` 和 `{typeLabel}图片`。
- `src/pages_facility/issue/detail.vue` 的 `onLoad` 从 options 设置 `detailId` 和 `source`，在 `options.baoxiu` 不存在时把导航标题设为 `报事详情`，调用 `initDict()` 和 `loadData(detailId.value, source.value)`，并用 `onAiKnowledgeQuote` 监听 `ai-knowledge-quote`。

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