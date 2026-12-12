# AnnexUpload 删除接口修复
苏州市房地产监测V3 项目 zhi2-web-admin 中公共组件 AnnexUpload 的删除逻辑写错，已修复：误调用 `DELETE /file/appendix/detail`，后端要求 `POST /file/appendix/delete` 传 ID 数组。

## 问题根因
- 原删除逻辑在 `AnnexUpload/index.vue` 的 `handleDelete(id)` 中误调用 `DELETE /file/appendix/detail`
- 后端实际要求 `POST /file/appendix/delete` 并传附件 ID 数组，导致删除失败
- 请求体应为附件 ID 数组（单个传 `[appendixId]`，批量传 `[id1, id2, ...]`）
- 预售方案维护页、EntrustSaleAddAppendix.vue 均使用该组件

## 修复内容
- `AnnexUpload/index.vue` 的 `handleDelete(id)` 改为 `this.$post('/file/appendix/delete', ids)`
- 实现方式与 `indemnity/components/detail.vue` 中的正确写法一致
- 修复后 `AnnexUpload/index.vue` 含 `file/appendix/delete` 调用，与接口修正一致

## 验证与审计
- 验证证据：extracted source=cursor project=苏州市房地产监测V3；extracted source=cursor session=8ce4793f-7535-4c0c-af5d-1eaf1173062c
- 2026-11-27T07:50:46+08:00 审计状态 valid：AnnexUpload/index.vue-449/455 命中 handleDelete 与 this.$post('/file/appendix/delete', ids)，删除接口修复属实。
- 2026-11-28T16:17:33+08:00 审计状态 valid：苏州市房地产监测V3 AnnexUpload/index.vue 含 file/appendix/delete 调用，与接口修正一致。

## 归属与文件
- 所属项目：苏州市房地产监测V3；来源会话ID：8ce4793f-7535-4c0c-af5d-1eaf1173062c
- 涉及文件：`AnnexUpload/index.vue`、`FileList.vue`、`ImageGrid.vue`、`utils/appendix.js`、`api/fwgl/fjgl.js`、`indemnity/components/detail.vue`、`presale/entrustSale/components/EntrustSaleAddAppendix.vue`、`presale/permit/plan/detail.vue`


<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "annexupload_delete_fix",
  "source_extraction_id": "e5951c3d608f47b882aad31450c0dca3",
  "version": 2,
  "memory_type": "entities"
}
-->