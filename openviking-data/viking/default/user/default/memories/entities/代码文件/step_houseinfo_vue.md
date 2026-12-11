# 房源信息页 stepHouseInfo.vue
src/pages/leaseContract/stepHouseInfo.vue 是租赁合同备案房源信息页，处于备案申请 5 步流程中的第 2 步。

## 流程
- 备案申请含 5 步：产权核验、房源信息、租赁信息、双方信息、附件提交。
- 房源信息页提示「请选择当前房屋用途与共有人信息，下方核验信息仅作展示」。
- stepHouseInfo.vue 的 confirmSave 模式：persistCoOwners → buildPropertyDraftSavePayload → saveLeaseContract。

## 关联记录
- 房源信息保存后的合同编号精度和接口请求问题分别见 `租赁合同合同编号精度问题` 与 `租赁合同备案C端接口映射`。

<!-- MEMORY_FIELDS
{
  "category": "代码文件",
  "name": "step_houseinfo_vue",
  "source_extraction_id": "8c1095ce0d6c4db88e9a235e11e3273c",
  "version": 1,
  "memory_type": "entities"
}
-->