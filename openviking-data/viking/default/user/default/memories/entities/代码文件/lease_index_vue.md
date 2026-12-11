# 租赁合同列表页 index.vue
src/pages/leaseContract/index.vue 是租赁合同备案列表入口，负责列表计数、详情跳转和申请身份选择弹层状态。

## 列表与跳转
- 拉取列表时若 pageNo === 1 且 data?.counts 存在，会按 TAB_LABELS 写入 counts.value[k]，缺失值默认为 0；列表数据取 (data && data.list) || []。
- openItem(item) 读取 item.leaseContractId，空值直接返回。
- openItem(item) 在 item.applicantType === '2' 时跳转 detailTenantry，否则跳转 detailLeaser，URL 为 `/pages/leaseContract/${page}?id=${id}`。

## 弹层状态
- showSave 与 showRole 是 __ref(false)，identity 来自 useIdentityStore()。
- pick 是 __ref('1')，confirmRole() 会把 showRole.value 设为 false。

<!-- MEMORY_FIELDS
{
  "category": "代码文件",
  "name": "lease_index_vue",
  "source_extraction_id": "8c1095ce0d6c4db88e9a235e11e3273c",
  "version": 1,
  "memory_type": "entities"
}
-->