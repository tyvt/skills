# 苏州市区租赁一件事H5仓库
苏州市区租赁一件事 H5 前端仓库，本地路径 D:\repository\苏州市区租赁一件事H5。

## 定位
- 租赁合同备案相关页面位于 src/pages/leaseContract，工具映射位于 src/utils/leaseContractForm.js，草稿状态位于 src/stores/draft.js。
- 备案 5 步流程见 `step_houseinfo_vue`，字段映射详见 `lease_contract_mapping`。

## 关联记录
- 页面拆分记录：propertyVerify.vue、index.vue、repeatRecord.vue、stepHouseInfo.vue。
- 接口、列表展示与草稿约定见 `租赁合同备案C端接口映射`，合同编号精度问题见 `租赁合同合同编号精度问题`。
- 请求封装、附件提交页与附件存储的细节分别见独立记录 `租赁合同请求封装`、`附件提交页与附件存储`。

<!-- MEMORY_FIELDS
{
  "category": "代码仓库",
  "name": "suzhou_lease_h5",
  "source_extraction_id": "8c1095ce0d6c4db88e9a235e11e3273c",
  "version": 10,
  "memory_type": "entities"
}
-->