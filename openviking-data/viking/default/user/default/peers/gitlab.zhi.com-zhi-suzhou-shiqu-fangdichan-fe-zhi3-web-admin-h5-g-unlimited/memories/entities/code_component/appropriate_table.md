# AppropriateTable.vue（实体记录）
AppropriateTable.vue is a Vue component in zhi2-web-admin for selecting, adding, listing, editing, and deleting building detail rows in unblock plan pages.

## Location
- File path: D:\repository\苏州市房地产监测V3\zhi2-web-admin\src\views\supervision\unblock\plan\components\AppropriateTable.vue.
- The inspected source covered lines 220-323 of 323; the component uses request, openListSelect, confirm, and msgSuccess.

## Add and List Behavior
- setData(selection) maps selected buildings to rows with buildingId, buildingNo, remark, fundPlanId or fundPlanChangeId based on currentRoute == 'plan', deliverType, nodeId, and versionId; rows are POSTed sequentially to addTableUrl, then getList runs on final code 200.
- handleAdd() sets dialogFormMode to add and dialogForm to null, then opens openListSelect titled '选择楼幢' using buildUrl, singleChoice false, showSearch false, outQueryParams, and columns buildingNo, regulatorArea, and buildArea.
- getList() skips requests without currentTab.versionId; it POSTs mainId, versionId, deliverType, pageNum, pageSize, and optional nodeId to listUrl, then sets planList from res.rows and total from res.total.

## Edit, Delete, and Selection State
- handleUpdate(row) sets dialogFormMode to edit and dialogForm to row.
- handleSelectionChange(selection) stores item[detailIdKey] values in ids and sets multiple to true when no rows are selected.
- handleDelete(row) uses row[detailIdKey] or ids, returns when no ids are available, confirms, POSTs a normalized id array to deleteUrl, refreshes the list, shows '删除成功', and clears table selection; init() is empty.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "category": "code_component",
  "name": "appropriate_table",
  "source_extraction_id": "e7c5c6c23c1f42ba85e05138704ec384",
  "version": 1,
  "memory_type": "entities"
}
-->